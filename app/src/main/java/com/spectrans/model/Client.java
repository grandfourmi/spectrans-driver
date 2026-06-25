package com.spectrans.model;

public class Client {

    private final Long id;
    private final String name;
    private final String phone;

    public Client(Long id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }
}


