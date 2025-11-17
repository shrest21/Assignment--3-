package com.flightapp.service.impl;

import com.flightapp.dto.SearchRequest;
import com.flightapp.model.Flight;
import com.flightapp.repository.FlightRepository;
import com.flightapp.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Override
    public Flight addFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    @Override
    public List<Flight> searchFlights(SearchRequest request) {

        LocalDateTime start = request.getDate().atStartOfDay();
        LocalDateTime end = request.getDate().atTime(23, 59, 59);

        return flightRepository.findByFromCityAndToCityAndDepartureTimeBetween(
                request.getFromCity(),
                request.getToCity(),
                start,
                end
        );
    }
}
