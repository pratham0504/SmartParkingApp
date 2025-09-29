package com.example.smartparkingapp.models;

import com.google.gson.annotations.SerializedName;

public class RegistrationResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    public RegistrationResponse() {
        // Default constructor
    }

    public RegistrationResponse(boolean success, String message) {
        this.success = success;
        this.message = message != null ? message : "No message";
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message != null ? message : "No message";
    }

    public void setMessage(String message) {
        this.message = message != null ? message : "No message";
    }

    @Override
    public String toString() {
        return "RegistrationResponse{" +
                "success=" + success +
                ", message='" + getMessage() + '\'' +
                '}';
    }
}