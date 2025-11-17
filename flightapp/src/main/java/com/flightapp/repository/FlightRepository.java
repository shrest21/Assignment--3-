package com.flightapp.repository;

import com.flightapp.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    List<Flight> findByFromCityAndToCityAndDepartureTimeBetween(
            String fromCity,
            String toCity,
            LocalDateTime startTime,
            LocalDateTime endTime
    );
}
