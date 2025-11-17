package com.flightapp.dto;

import java.util.List;

public class BookingRequest {

    private String email;
    private List<PassengerDto> passengers;

    public BookingRequest() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<PassengerDto> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<PassengerDto> passengers) {
        this.passengers = passengers;
    }
}
