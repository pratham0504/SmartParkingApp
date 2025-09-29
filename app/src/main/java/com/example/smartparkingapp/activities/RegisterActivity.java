package com.example.smartparkingapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartparkingapp.R;
import com.example.smartparkingapp.api.ApiService;
import com.example.smartparkingapp.api.RetrofitClient;
import com.example.smartparkingapp.models.RegistrationResponse;
import com.example.smartparkingapp.utils.Constants;
import com.google.android.material.button.MaterialButton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword, etConfirmPassword;
    private ProgressBar progressBar;
    private MaterialButton btnRegister;
    private TextView tvLoginLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        progressBar = findViewById(R.id.progressBar);
        btnRegister = findViewById(R.id.btnRegister);
        tvLoginLink = findViewById(R.id.tvLoginLink);

        // Event listeners
        btnRegister.setOnClickListener(v -> registerUser());
        tvLoginLink.setOnClickListener(v -> startActivity(new Intent(RegisterActivity.this, LoginActivity.class)));
    }

    private void registerUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // Input validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false);

        // Use dynamic URL for registration
        String registerUrl = Constants.REGISTER_URL;

        // Make the API call using Retrofit
        ApiService apiService = RetrofitClient.getApiService();
        Call<RegistrationResponse> call = apiService.register(registerUrl, name, email, password);

        call.enqueue(new Callback<RegistrationResponse>() {
            @Override
            public void onResponse(Call<RegistrationResponse> call, Response<RegistrationResponse> response) {
                progressBar.setVisibility(View.GONE);
                btnRegister.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    RegistrationResponse registrationResponse = response.body();
                    handleSuccessfulRegistration(registrationResponse);
                } else {
                    handleErrorResponse(response);
                }
            }

            @Override
            public void onFailure(Call<RegistrationResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnRegister.setEnabled(true);

                if (t instanceof com.google.gson.JsonSyntaxException) {
                    Toast.makeText(RegisterActivity.this,
                            "Registration may have succeeded but server response was not in expected format. Please try logging in.",
                            Toast.LENGTH_LONG).show();
                    startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this,
                            "Network Error: " + t.getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void handleSuccessfulRegistration(RegistrationResponse response) {
        String message = response.getMessage();
        Toast.makeText(RegisterActivity.this, message, Toast.LENGTH_LONG).show();

        if (response.isSuccess()) {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        }
    }

    private void handleErrorResponse(Response<RegistrationResponse> response) {
        try {
            if (response.errorBody() != null) {
                String errorBodyStr = response.errorBody().string();
                Toast.makeText(RegisterActivity.this, "Error: " + errorBodyStr, Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(RegisterActivity.this, "Error processing the response", Toast.LENGTH_SHORT).show();
        }
    }
}