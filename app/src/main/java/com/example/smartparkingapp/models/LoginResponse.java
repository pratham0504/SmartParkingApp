package com.example.smartparkingapp.models;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {

    @SerializedName("success")  // Change status to success for better readability
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("user")
    private User user;

    // Used to check if login was successful
    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public User getUser() {
        return user;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "LoginResponse{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", user=" + user +
                '}';
    }
}