package com.payment.core;

public class RideRecord {
    public String boardingLocation;
    public String alightingLocation;
    public double distance;
    public double estimatedCost;
    public double estimatedTime;

    public RideRecord(String boardingLocation, String alightingLocation, double distance, double estimatedTime) {
        this.boardingLocation = boardingLocation;
        this.alightingLocation = alightingLocation;
        this.distance = distance;
        this.estimatedTime = estimatedTime;
        
        // 核心邏輯：每公里 25 元
        this.estimatedCost = distance * 25.0; 
    }

    public String getBoardingLocation() { return this.boardingLocation; }
    public String getAlightingLocation() { return this.alightingLocation; }
    public double getDistance() { return this.distance; }
    public double getEstimatedCost() { return this.estimatedCost; }
    public double getEstimatedTime() { return this.estimatedTime; }
}