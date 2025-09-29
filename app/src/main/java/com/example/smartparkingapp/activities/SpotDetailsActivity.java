package com.example.smartparkingapp.activities;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartparkingapp.R;
import com.example.smartparkingapp.api.ApiService;
import com.example.smartparkingapp.api.RetrofitClient;
import com.example.smartparkingapp.utils.Constants;  // Import Constants class
import com.google.android.material.button.MaterialButton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import okhttp3.ResponseBody;

public class SpotDetailsActivity extends AppCompatActivity {

    private static final String TAG = "SpotDetailsActivity";

    private TextView spotNameTextView;
    private TextView locationTextView;
    private TextView availabilityTextView;
    private TextView latitudeTextView;
    private TextView longitudeTextView;
    private TextView objectIdTextView;
    private TextView codeTextView;
    private TextView totalTextView;
    private ImageView spotImageView;
    private MaterialButton reserveButton;

    private long availableSlots;
    private String objectId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spot_details);

        // Initialize Views
        spotNameTextView = findViewById(R.id.spotNameTextView);
        locationTextView = findViewById(R.id.spotLocationTextView);
        availabilityTextView = findViewById(R.id.spotAvailabilityTextView);
        latitudeTextView = findViewById(R.id.latitudeTextView);
        longitudeTextView = findViewById(R.id.longitudeTextView);
        objectIdTextView = findViewById(R.id.objectIdTextView);
        codeTextView = findViewById(R.id.spotCodeTextView);
        totalTextView = findViewById(R.id.totalTextView);
        spotImageView = findViewById(R.id.spotImageView);
        reserveButton = findViewById(R.id.btnReserveSpot);

        // Get extras from Intent
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            Log.e(TAG, "No extras in intent!");
            finish();
            return;
        }

        String name = extras.getString("spot_name", "Unknown");
        String location = extras.getString("location", "N/A");
        double latitude = extras.getDouble("latitude", 0.0);
        double longitude = extras.getDouble("longitude", 0.0);
        objectId = extras.getString("object_id", "N/A");
        String code = extras.getString("code", "N/A");
        String totalRaw = extras.getString("total", "0");

        long total = parseTotalSafely(totalRaw);
        availableSlots = total;

        Log.d(TAG, "Parsed total slots: " + total);

        String availability;
        if (availableSlots <= 0) {
            availability = "Full";
        } else {
            availability = "Available (" + availableSlots + " slots)";
        }

        // Populate UI
        spotNameTextView.setText(name);
        locationTextView.setText("Location: " + location);
        availabilityTextView.setText("Availability: " + availability);
        latitudeTextView.setText(String.format("Latitude: %.5f", latitude));
        longitudeTextView.setText(String.format("Longitude: %.5f", longitude));
        objectIdTextView.setText("Object ID: " + objectId);
        codeTextView.setText("Code: " + code);
        totalTextView.setText("Total: " + total);

        reserveButton.setOnClickListener(v -> {
            if (availableSlots > 0) {
                availableSlots--;
                Toast.makeText(this, "Spot Reserved! Available slots: " + availableSlots, Toast.LENGTH_SHORT).show();
                availabilityTextView.setText("Availability: Available (" + availableSlots + " slots)");

                // Call API to update slot on server
                updateSlotOnServer(objectId);
            } else {
                Toast.makeText(this, "Sorry, this parking spot is full!", Toast.LENGTH_LONG).show();
            }
        });
    }

    private long parseTotalSafely(String rawTotal) {
        try {
            String cleaned = rawTotal.replace("\"", "").trim();
            return Long.parseLong(cleaned);
        } catch (NumberFormatException e) {
            Log.e(TAG, "Failed to parse total: " + rawTotal, e);
            return 0;
        }
    }

    private void updateSlotOnServer(String objectId) {
        ApiService apiService = RetrofitClient.getInstance().create(ApiService.class);

        // Use the constant from Constants class
        String url = Constants.UPDATE_SPOT_STATUS_URL;  // Use the constant URL here

        // Now call reserveSlot with both the URL and objectId
        Call<ResponseBody> call = apiService.reserveSlot(url, objectId);

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    Log.d(TAG, "Slot reserved on server successfully!");
                } else {
                    Log.e(TAG, "Failed to reserve slot on server: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.e(TAG, "Server error: ", t);
            }
        });
    }
}