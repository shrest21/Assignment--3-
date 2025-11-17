package com.flightapp.service.impl;

import com.flightapp.dto.BookingRequest;
import com.flightapp.dto.PassengerDto;
import com.flightapp.model.Booking;
import com.flightapp.model.Flight;
import com.flightapp.model.Passenger;
import com.flightapp.repository.BookingRepository;
import com.flightapp.repository.FlightRepository;
import com.flightapp.service.BookingService;
import com.flightapp.util.PnrGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public Booking bookTicket(Long flightId, BookingRequest request) {

        // Fetch the flight
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        int seatsRequested = request.getPassengers().size();

        // Check seat availability
        if (flight.getAvailableSeats() < seatsRequested) {
            throw new RuntimeException("Not enough seats available");
        }

        // Convert PassengerDto → Passenger entity
        List<Passenger> passengers = request.getPassengers().stream()
                .map(dto -> {
                    Passenger p = new Passenger();
                    p.setName(dto.getName());
                    p.setGender(dto.getGender());
                    p.setAge(dto.getAge());
                    p.setSeatNumber(dto.getSeatNumber());
                    return p;
                })
                .collect(Collectors.toList());

        // Calculate total amount
        double totalAmount = seatsRequested * flight.getPrice();

        // Create Booking object
        Booking booking = new Booking();
        booking.setPnr(PnrGenerator.generate());
        booking.setEmail(request.getEmail());
        booking.setBookingTime(LocalDateTime.now());
        booking.setJourneyDate(flight.getDepartureTime());
        booking.setSeatsBooked(seatsRequested);
        booking.setAmount(totalAmount);
        booking.setPassengers(passengers);

        // Deduct seats
        flight.setAvailableSeats(flight.getAvailableSeats() - seatsRequested);
        flightRepository.save(flight);

        // Save booking
        bookingRepository.save(booking);

        return booking;
    }

    @Override
    public Booking getTicketByPnr(String pnr) {
        return bookingRepository.findById(pnr)
                .orElseThrow(() -> new RuntimeException("PNR not found"));
    }

    @Override
    public List<Booking> getBookingHistory(String email) {
        return bookingRepository.findByEmail(email);
    }

    @Override
    public Booking cancelBooking(String pnr) {

        Booking booking = bookingRepository.findById(pnr)
                .orElseThrow(() -> new RuntimeException("PNR not found"));

        if (booking.isCancelled()) {
            throw new RuntimeException("Booking already cancelled");
        }

        // Allow cancellation ONLY if more than 24 hours before departure
        LocalDateTime nowPlus24 = LocalDateTime.now().plusHours(24);

        if (!nowPlus24.isBefore(booking.getJourneyDate())) {
            throw new RuntimeException("Cannot cancel within 24 hours of journey");
        }

        booking.setCancelled(true);
        booking.setCancelledAt(LocalDateTime.now());

        bookingRepository.save(booking);

        return booking;
    }
}
