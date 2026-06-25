package com.spectrans.data;

import com.spectrans.model.*;

import java.time.LocalDate;
import java.util.List;

public class MockTripRepository {

    public TripAssignment getTrip() {

        Vehicle vehicle = new Vehicle("AB123CD");

        Client clientOne = new Client(1L, "Client One", null);
        Client clientTwo = new Client(2L, "Client Two", null);
        Client clientThree = new Client(3L, "Client Three", null);

        Location locationOne = new Location(
                1L,
                "Камышовая 28/1",
                clientOne,
                3.0,
                2,
                "С пяти до семи"
        );

        Location locationTwo = new Location(
                2L,
                "Ленина 10",
                clientTwo,
                1.5,
                1,
                "Позвонить за 10 минут"
        );

        Location locationThree = new Location(
                3L,
                "Складская 5",
                clientThree,
                4.2,
                3,
                "Въезд со стороны ворот"
        );

        LoadingPoint pointOne = new LoadingPoint();
        pointOne.setId(1L);
        pointOne.setLocation(locationOne);

        LoadingPoint pointTwo = new LoadingPoint();
        pointTwo.setId(2L);
        pointTwo.setLocation(locationTwo);

        LoadingPoint pointThree = new LoadingPoint();
        pointThree.setId(3L);
        pointThree.setLocation(locationThree);

        Route route = new Route(List.of(pointOne, pointTwo, pointThree));

        return new TripAssignment(
                1L,
                vehicle,
                route,
                LocalDate.now()
        );
    }
}