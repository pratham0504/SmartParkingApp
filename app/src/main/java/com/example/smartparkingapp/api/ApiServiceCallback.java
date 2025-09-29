package com.example.smartparkingapp.api;

public interface ApiServiceCallback {
    void onResponse(String response);  // Called when the request is successful
    void onError(String error);        // Called when there is an error in the request
    void onError(int statusCode, String errorMessage); // New method to handle errors with status codes
}