package com.example.smartparkingapp.models;

public class ParkingHistory {

    private int id;
    private String spotName;
    private String timestamp;

    // Constructor
    public ParkingHistory(int id, String spotName, String timestamp) {
        this.id = id;
        this.spotName = spotName;
        this.timestamp = timestamp;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getSpotName() {
        return spotName;
    }

    public String getTimestamp() {
        return timestamp;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setSpotName(String spotName) {
        this.spotName = spotName;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    // Override toString method for better debugging
    @Override
    public String toString() {
        return "ParkingHistory{" +
                "id=" + id +
                ", spotName='" + spotName + '\'' +
                ", timestamp='" + timestamp + '\'' +
                '}';
    }

    // Optionally, you can add methods to compare two ParkingHistory objects if needed
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ParkingHistory that = (ParkingHistory) obj;
        return id == that.id &&
                spotName.equals(that.spotName) &&
                timestamp.equals(that.timestamp);
    }

    @Override
    public int hashCode() {
        int result = Integer.hashCode(id);
        result = 31 * result + spotName.hashCode();
        result = 31 * result + timestamp.hashCode();
        return result;
    }
}