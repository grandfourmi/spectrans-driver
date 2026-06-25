package com.spectrans.service;

import com.spectrans.api.TripApiClient;
import com.spectrans.model.TripAssignment;
import com.spectrans.parser.TripAssignmentParser;

import com.google.gson.Gson;
import com.spectrans.dto.CompletePointRequest;

public class TripService {

    private final Gson gson = new Gson();

    private final TripApiClient apiClient = new TripApiClient();
    private final TripAssignmentParser parser = new TripAssignmentParser();

    public TripAssignment getTripAssignment() {
        String json = apiClient.getTripJson();
        return parser.parse(json);
    }

    public void completePoint(Long pointId, int actualTankCount, double actualVolume) {
        CompletePointRequest request =
                new CompletePointRequest(pointId, actualTankCount, actualVolume);

        String json = gson.toJson(request);

        apiClient.completePoint(json);
    }
}