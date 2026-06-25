package com.spectrans.dto;

public class LoadingPointDto {

    private Long id;
    private String clientName;
    private String address;
    private double expectedVolume;
    private int expectedTankCount;
    private String note;

    private String phone;

    public Long getId() {
        return id;
    }

    public String getClientName() {
        return clientName;
    }

    public String getAddress() {
        return address;
    }

    public double getExpectedVolume() {
        return expectedVolume;
    }

    public int getExpectedTankCount() {
        return expectedTankCount;
    }

    public String getNote() {
        return note;
    }

    public String getPhone() {
        return phone;
    }
}