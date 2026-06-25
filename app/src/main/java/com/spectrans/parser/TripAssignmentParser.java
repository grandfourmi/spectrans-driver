package com.spectrans.parser;

import com.google.gson.Gson;
import com.spectrans.dto.LoadingPointDto;
import com.spectrans.dto.TripAssignmentDto;
import com.spectrans.model.Client;
import com.spectrans.model.LoadingPoint;
import com.spectrans.model.Location;
import com.spectrans.model.Route;
import com.spectrans.model.TripAssignment;
import com.spectrans.model.Vehicle;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TripAssignmentParser {

    public TripAssignment parse(String json) {
        Gson gson = new Gson();

        TripAssignmentDto dto =
                gson.fromJson(json, TripAssignmentDto.class);

        Vehicle vehicle = new Vehicle(dto.getVehicleNumber());

        List<LoadingPoint> points = new ArrayList<>();

        for (LoadingPointDto pointDto : dto.getLoadingPoints()) {
            Client client = new Client(
                    null,
                    pointDto.getClientName(),
                    pointDto.getPhone()
            );

            Location location = new Location(
                    pointDto.getId(),
                    pointDto.getAddress(),
                    client,
                    pointDto.getExpectedVolume(),
                    pointDto.getExpectedTankCount(),
                    pointDto.getNote()
            );

            LoadingPoint point = new LoadingPoint();
            point.setId(pointDto.getId());
            point.setLocation(location);

            points.add(point);
        }

        Route route = new Route(points);

        return new TripAssignment(
                dto.getId(),
                vehicle,
                route,
                LocalDate.parse(dto.getWorkDay())
        );
    }
}