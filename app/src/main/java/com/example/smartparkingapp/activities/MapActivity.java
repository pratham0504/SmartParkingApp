package com.example.smartparkingapp.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import org.xmlpull.v1.XmlPullParserException;
import com.example.smartparkingapp.R;
import com.example.smartparkingapp.api.ApiService;
import com.example.smartparkingapp.api.RetrofitClient;
import com.example.smartparkingapp.models.ParkingSpot;
import com.example.smartparkingapp.utils.Constants;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.maps.android.data.kml.KmlLayer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {

    private MapView mapView;
    private GoogleMap mMap;
    private List<ParkingSpot> parkingSpots = new ArrayList<>();
    private boolean isKmlLoaded = false;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        mapView = findViewById(R.id.mapView);
        if (mapView != null) {
            mapView.onCreate(savedInstanceState);
            mapView.getMapAsync(this);
        }

        fetchParkingSpots();
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        MapsInitializer.initialize(this);
        mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);

        if (!isKmlLoaded) {
            try {
                KmlLayer kmlLayer = new KmlLayer(mMap, R.raw.mumbai_parking, getApplicationContext());
                kmlLayer.addLayerToMap();
                isKmlLoaded = true;
            } catch (IOException | XmlPullParserException e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load KML file", Toast.LENGTH_SHORT).show();
            }
        }

        addParkingSpotMarkers();
    }

    private void fetchParkingSpots() {
        ApiService apiService = RetrofitClient.getApiService();
        String getSpotsUrl = Constants.GET_SPOTS_URL;

        Call<List<ParkingSpot>> call = apiService.getParkingSpots(getSpotsUrl);
        call.enqueue(new Callback<List<ParkingSpot>>() {
            @Override
            public void onResponse(Call<List<ParkingSpot>> call, Response<List<ParkingSpot>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    parkingSpots.clear();
                    parkingSpots.addAll(response.body());

                    if (mMap != null) {
                        addParkingSpotMarkers();
                    }
                } else {
                    Toast.makeText(MapActivity.this, "No available spots found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ParkingSpot>> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(MapActivity.this, "Error fetching parking data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void addParkingSpotMarkers() {
        if (mMap == null || parkingSpots.isEmpty()) return;

        mMap.clear();  // Optional: clear previous markers if needed

        for (ParkingSpot spot : parkingSpots) {
            LatLng location = new LatLng(spot.getLatitude(), spot.getLongitude());
            mMap.addMarker(new MarkerOptions().position(location).title(spot.getSpotName()));
        }

        // Move camera to first spot
        LatLng firstSpot = new LatLng(parkingSpots.get(0).getLatitude(), parkingSpots.get(0).getLongitude());
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(firstSpot, 15));
    }

    @Override protected void onResume() { super.onResume(); if (mapView != null) mapView.onResume(); }
    @Override protected void onPause() { super.onPause(); if (mapView != null) mapView.onPause(); }
    @Override protected void onDestroy() { super.onDestroy(); if (mapView != null) mapView.onDestroy(); }
    @Override public void onLowMemory() { super.onLowMemory(); if (mapView != null) mapView.onLowMemory(); }
}