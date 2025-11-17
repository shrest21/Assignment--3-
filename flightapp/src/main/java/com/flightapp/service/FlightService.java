package com.flightapp.service;

import com.flightapp.dto.SearchRequest;
import com.flightapp.model.Flight;

import java.util.List;

public interface FlightService {

    Flight addFlight(Flight flight);

    List<Flight> searchFlights(SearchRequest request);
}
