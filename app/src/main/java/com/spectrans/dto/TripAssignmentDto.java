package com.spectrans.dto;

import java.util.List;

public class TripAssignmentDto {

    private Long id;
    private String vehicleNumber;
    private String workDay;
    private List<LoadingPointDto> loadingPoints;

    public Long getId() {
        return id;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getWorkDay() {
        return workDay;
    }

    public List<LoadingPointDto> getLoadingPoints() {
        return loadingPoints;
    }
}