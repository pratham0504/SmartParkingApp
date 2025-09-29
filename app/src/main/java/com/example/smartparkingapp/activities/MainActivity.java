package com.example.smartparkingapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartparkingapp.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Smart Parking Dashboard");
    }


    public void onViewMapClicked(View view) {
        startActivity(new Intent(this, MapViewActivity.class));
    }
}