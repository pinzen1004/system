package com.payment.core;

public class Passenger extends User {
    private String passengerId;
    private String name;
    private String phone;
    private String email;
    private String pickupLocation;
    private String defaultPaymentMethod;
    private String dropoffLocation;
    private double estimatedFare;
    private String estimatedRideTime;
    private String estimatedPickupTime;
    private String estimatedDropoffTime;
    private double totalDistance;

    public Passenger(String username, String password, String passengerId, String name) {
        super(username, password, "PASSENGER");
        this.passengerId = passengerId;
        this.name = name;
        this.phone = "";
        this.email = "";
        this.pickupLocation = "";
        this.defaultPaymentMethod = "現金";
        this.dropoffLocation = "";
        this.estimatedFare = 0.0;
        this.estimatedRideTime = "";
        this.estimatedPickupTime = "";
        this.estimatedDropoffTime = "";
        this.totalDistance = 0.0;
    }

    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getPickupLocation() { return pickupLocation; }
    public String getDefaultPaymentMethod() { return defaultPaymentMethod; }
    public String getDropoffLocation() { return dropoffLocation; }
    public double getEstimatedFare() { return estimatedFare; }
    public String getEstimatedRideTime() { return estimatedRideTime; }
    public String getEstimatedPickupTime() { return estimatedPickupTime; }
    public String getEstimatedDropoffTime() { return estimatedDropoffTime; }
    public double getTotalDistance() { return totalDistance; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    public void setDefaultPaymentMethod(String defaultPaymentMethod) { this.defaultPaymentMethod = defaultPaymentMethod; }
    public void setDropoffLocation(String dropoffLocation) { this.dropoffLocation = dropoffLocation; }
    public void setEstimatedFare(double estimatedFare) { this.estimatedFare = estimatedFare; }
    public void setEstimatedRideTime(String estimatedRideTime) { this.estimatedRideTime = estimatedRideTime; }
    public void setEstimatedPickupTime(String estimatedPickupTime) { this.estimatedPickupTime = estimatedPickupTime; }
    public void setEstimatedDropoffTime(String estimatedDropoffTime) { this.estimatedDropoffTime = estimatedDropoffTime; }
    public void setTotalDistance(double totalDistance) { this.totalDistance = totalDistance; }
}