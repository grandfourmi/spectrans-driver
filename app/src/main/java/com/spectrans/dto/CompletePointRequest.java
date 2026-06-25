package com.spectrans.dto;

public class CompletePointRequest {

    private final Long pointId;
    private final int actualTankCount;
    private final double actualVolume;

    public CompletePointRequest(Long pointId, int actualTankCount, double actualVolume) {
        this.pointId = pointId;
        this.actualTankCount = actualTankCount;
        this.actualVolume = actualVolume;
    }
}