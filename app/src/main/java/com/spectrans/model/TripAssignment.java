package com.spectrans.model;

import java.time.LocalDate;

public class TripAssignment {

    Long id;
    Vehicle vehicle;
    Route route;
    LocalDate workDay;

    public TripAssignment(Long id, Vehicle vehicle, Route route, LocalDate workDay) {
        this.id = id;
        this.vehicle = vehicle;
        this.route = route;
        this.workDay = workDay;
    }

    public Long getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Route getRoute() {
        return route;
    }

    public LocalDate getWorkDay() {
        return workDay;
    }
}
