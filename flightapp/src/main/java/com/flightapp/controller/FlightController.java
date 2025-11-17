package com.flightapp.controller;

import com.flightapp.dto.SearchRequest;
import com.flightapp.model.Flight;
import com.flightapp.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1.0/flight")
@CrossOrigin
public class FlightController {

    @Autowired
    private FlightService flightService;

    // ADD INVENTORY
    @PostMapping("/airline/inventory/add")
    public ResponseEntity<Flight> addInventory(@RequestBody Flight flight) {
        Flight saved = flightService.addFlight(flight);
        return ResponseEntity.ok(saved);
    }

    // SEARCH FLIGHTS
    @PostMapping("/search")
    public ResponseEntity<List<Flight>> searchFlights(@RequestBody SearchRequest request) {
        List<Flight> flights = flightService.searchFlights(request);
        return ResponseEntity.ok(flights);
    }
}
