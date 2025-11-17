package com.flightapp.service;

import com.flightapp.dto.BookingRequest;
import com.flightapp.model.Booking;

import java.util.List;

public interface BookingService {

    Booking bookTicket(Long flightId, BookingRequest request);

    Booking getTicketByPnr(String pnr);

    List<Booking> getBookingHistory(String email);

    Booking cancelBooking(String pnr);
}
