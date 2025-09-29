package com.example.smartparkingapp.models;

public class HistoryEntry {

    private int id;
    private int spotId;
    private String timestamp;

    public HistoryEntry(int id, int spotId, String timestamp) {
        this.id = id;
        this.spotId = spotId;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public int getSpotId() {
        return spotId;
    }

    public String getTimestamp() {
        return timestamp;
    }
}