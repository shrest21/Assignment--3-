package com.flightapp.controller;

import com.flightapp.dto.BookingRequest;
import com.flightapp.model.Booking;
import com.flightapp.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1.0/flight")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // BOOK TICKET
    @PostMapping("/booking/{flightId}")
    public ResponseEntity<Booking> bookTicket(
            @PathVariable Long flightId,
            @RequestBody BookingRequest request) {

        Booking booking = bookingService.bookTicket(flightId, request);
        return ResponseEntity.ok(booking);
    }

    // GET TICKET BY PNR
    @GetMapping("/ticket/{pnr}")
    public ResponseEntity<Booking> getTicket(@PathVariable String pnr) {
        Booking booking = bookingService.getTicketByPnr(pnr);
        return ResponseEntity.ok(booking);
    }

    // BOOKING HISTORY BY EMAIL
    @GetMapping("/booking/history/{email}")
    public ResponseEntity<List<Booking>> getHistory(@PathVariable String email) {
        return ResponseEntity.ok(bookingService.getBookingHistory(email));
    }

    // CANCEL TICKET
    @DeleteMapping("/booking/cancel/{pnr}")
    public ResponseEntity<Booking> cancelTicket(@PathVariable String pnr) {
        Booking cancelled = bookingService.cancelBooking(pnr);
        return ResponseEntity.ok(cancelled);
    }
}
