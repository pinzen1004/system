package com.payment.core;

public class Driver extends User {
    private String driverId;
    private String name;

    public Driver(String username, String password, String driverId, String name) {
        super(username, password, "DRIVER");
        this.driverId = driverId;
        this.name = name;
    }

    public String getDriverId() { return driverId; }
    public String getName() { return name; }
}