package com.example.smartparkingapp.models;

public class User {
    private int id;                // User ID (from the backend)
    private String name;           // User name
    private String email;          // User email
    private String password;       // User password
    private boolean error;         // Error flag (true if an error occurred during API response)
    private String message;        // Message (API response message, e.g., success or error message)

    // Constructors
    public User() {}

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // ID - To get and set the user's ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Name - To get and set the user's name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Email - To get and set the user's email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Password - To get and set the user's password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Error flag - true if an error occurred during registration/login (as per backend response)
    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    // Message - To store success/error messages from the backend
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}