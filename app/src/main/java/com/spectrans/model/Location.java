package com.spectrans.model;

public class Location {

    private final Long id;

    private final String address;
    private final Client client;

    private final double volumeLoading;
    private final int numberTanks;

    private final String note;

    public Location(Long id, String address, Client client, double volumeLoading, int numberTanks, String note) {
        this.id = id;
        this.address = address;
        this.client = client;
        this.volumeLoading = volumeLoading;
        this.numberTanks = numberTanks;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public Client getClient() {
        return client;
    }

    public double getVolumeLoading() {
        return volumeLoading;
    }

    public int getNumberTanks() {
        return numberTanks;
    }

    public String getNote() {
        return note;
    }
}
