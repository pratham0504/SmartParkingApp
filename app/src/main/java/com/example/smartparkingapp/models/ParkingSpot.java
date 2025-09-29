package com.example.smartparkingapp.models;

public class ParkingSpot {
    private String spotName;
    private double latitude;
    private double longitude;
    private String objectId;
    private String code;
    private String location;
    private String status;
    private String total; // Total as String

    // Constructor
    public ParkingSpot(String spotName, double latitude, double longitude, String objectId, String code, String location, String status, String total) {
        this.spotName = spotName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.objectId = objectId;
        this.code = code;
        this.location = location;
        this.status = status;
        this.total = total;
    }

    public String getSpotName() {
        return spotName;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getObjectId() {
        return objectId;
    }

    public String getCode() {
        return code;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public String getTotal() {
        return total;
    }

    // Add this method to match getAvailability() usage
    public String getAvailability() {
        return status;
    }
}