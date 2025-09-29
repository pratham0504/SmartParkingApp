package com.example.smartparkingapp.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartparkingapp.R;
import com.example.smartparkingapp.api.ApiService;
import com.example.smartparkingapp.api.RetrofitClient;
import com.example.smartparkingapp.models.ParkingHistory;
import com.example.smartparkingapp.adapters.ParkingHistoryAdapter;
import com.example.smartparkingapp.utils.Constants;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ParkingHistoryActivity extends AppCompatActivity {

    private RecyclerView historyRecyclerView;
    private ArrayList<ParkingHistory> parkingHistoryList;
    private ParkingHistoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        historyRecyclerView = findViewById(R.id.historyRecyclerView);
        parkingHistoryList = new ArrayList<>();

        // Set up RecyclerView
        historyRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Fetch parking history from backend
        fetchParkingHistory();
    }

    private void fetchParkingHistory() {
        ApiService apiService = RetrofitClient.getApiService();

        // Use the dynamic GET_HISTORY_URL from Constants
        String getHistoryUrl = Constants.GET_HISTORY_URL; // Get the dynamic URL

        // Call the correct API endpoint using dynamic URL
        Call<List<ParkingHistory>> call = apiService.getHistory(getHistoryUrl); // Pass dynamic URL
        call.enqueue(new Callback<List<ParkingHistory>>() {
            @Override
            public void onResponse(Call<List<ParkingHistory>> call, Response<List<ParkingHistory>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    parkingHistoryList.clear();
                    parkingHistoryList.addAll(response.body());

                    // Set the adapter for RecyclerView
                    adapter = new ParkingHistoryAdapter(ParkingHistoryActivity.this, parkingHistoryList);
                    historyRecyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(ParkingHistoryActivity.this, "No history found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ParkingHistory>> call, Throwable t) {
                Toast.makeText(ParkingHistoryActivity.this, "Error fetching data", Toast.LENGTH_SHORT).show();
            }
        });
    }
}