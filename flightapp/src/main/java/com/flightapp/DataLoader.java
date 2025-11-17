package com.flightapp;

import com.flightapp.model.Flight;
import com.flightapp.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final FlightRepository flightRepository;

    public DataLoader(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // Sample flight 1
        Flight f1 = new Flight();
        f1.setAirlineName("Indigo");
        f1.setAirlineCode("6E");
        f1.setFromCity("Bengaluru");
        f1.setToCity("Delhi");
        f1.setDepartureTime(LocalDateTime.of(2025, 11, 25, 6, 0));
        f1.setArrivalTime(LocalDateTime.of(2025, 11, 25, 9, 0));
        f1.setTotalSeats(180);
        f1.setAvailableSeats(180);
        f1.setPrice(4500.0);

        // Sample flight 2
        Flight f2 = new Flight();
        f2.setAirlineName("Air India");
        f2.setAirlineCode("AI");
        f2.setFromCity("Bengaluru");
        f2.setToCity("Mumbai");
        f2.setDepartureTime(LocalDateTime.of(2025, 12, 10, 14, 0));
        f2.setArrivalTime(LocalDateTime.of(2025, 12, 10, 16, 0));
        f2.setTotalSeats(200);
        f2.setAvailableSeats(200);
        f2.setPrice(5500.0);

        flightRepository.save(f1);
        flightRepository.save(f2);

        System.out.println("Sample flight data loaded successfully.");
    }
}
