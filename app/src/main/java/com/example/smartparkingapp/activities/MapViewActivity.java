package com.example.smartparkingapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartparkingapp.R;
import com.example.smartparkingapp.models.ParkingSpot;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class MapViewActivity extends AppCompatActivity implements OnMapReadyCallback {

    private static final String TAG = "MapViewActivity";
    private static final LatLng MUMBAI_LOCATION = new LatLng(19.0760, 72.8777);

    private MapView mapView;
    private GoogleMap mMap;
    private final Map<Marker, ParkingSpot> markerSpotMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        mapView = findViewById(R.id.mapView);
        if (mapView != null) {
            mapView.onCreate(savedInstanceState);
            mapView.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        try {
            MapsInitializer.initialize(this);
            mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(MUMBAI_LOCATION, 12));

            parseCSVAndAddMarkers();
            setupCustomInfoWindow();
            setupMarkerClickListener();

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing map: " + e.getMessage(), Toast.LENGTH_LONG).show();
            Log.e(TAG, "Map initialization error", e);
        }
    }

    private void parseCSVAndAddMarkers() {
        try {
            InputStream inputStream = getResources().openRawResource(R.raw.mumbai_parking);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            // Skip the header
            reader.readLine();

            String line;
            int rowNum = 1;

            while ((line = reader.readLine()) != null) {
                rowNum++;

                String[] values = splitCSVLine(line);

                if (values.length < 9) {
                    Log.e(TAG, "Row " + rowNum + " has insufficient columns.");
                    continue;
                }

                try {
                    double x = Double.parseDouble(cleanValue(values[0]));
                    double y = Double.parseDouble(cleanValue(values[1]));
                    String name = cleanValue(values[2]);
                    String objectId = cleanValue(values[3]);
                    String code = cleanValue(values[4]);
                    String totalValue = cleanValue(values[8]);
                    String areaLot = (values.length > 9) ? cleanValue(values[9]) : "";

                    String total = totalValue;
                    String status = "Available";

                    if (!isNumeric(total) || Long.parseLong(total) <= 0) {
                        status = "Full";
                    }

                    ParkingSpot spot = new ParkingSpot(name, y, x, objectId, code, areaLot, status, total);

                    LatLng position = new LatLng(y, x);
                    MarkerOptions options = new MarkerOptions()
                            .position(position)
                            .title(name);

                    if ("Available".equalsIgnoreCase(status)) {
                        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
                    } else {
                        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
                    }

                    Marker marker = mMap.addMarker(options);
                    if (marker != null) {
                        markerSpotMap.put(marker, spot);
                    }

                } catch (Exception e) {
                    Log.e(TAG, "Error parsing row " + rowNum + ": " + e.getMessage());
                }
            }

            reader.close();

        } catch (Exception e) {
            Log.e(TAG, "Error reading CSV: ", e);
            Toast.makeText(this, "Failed to load parking data.", Toast.LENGTH_LONG).show();
        }
    }

    private void setupCustomInfoWindow() {
        mMap.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter() {
            @Override
            public View getInfoWindow(Marker marker) {
                View view = getLayoutInflater().inflate(R.layout.item_parking_spot, null);

                ParkingSpot spot = markerSpotMap.get(marker);

                if (spot != null) {
                    TextView nameTextView = view.findViewById(R.id.spot_name);
                    TextView availableSlotsTextView = view.findViewById(R.id.available_slots); // updated
                    TextView statusTextView = view.findViewById(R.id.status);

                    nameTextView.setText(spot.getSpotName());
                    availableSlotsTextView.setText("Available Slots: " + spot.getTotal()); // showing slots here
                    statusTextView.setText(spot.getStatus());

                    if ("Available".equalsIgnoreCase(spot.getStatus())) {
                        statusTextView.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                    } else {
                        statusTextView.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                    }
                }

                return view;
            }

            @Override
            public View getInfoContents(Marker marker) {
                return null; // Use default frame
            }
        });
    }

    private void setupMarkerClickListener() {
        mMap.setOnInfoWindowClickListener(marker -> {
            ParkingSpot spot = markerSpotMap.get(marker);
            if (spot != null) {
                Intent intent = new Intent(MapViewActivity.this, SpotDetailsActivity.class);
                intent.putExtra("spot_name", spot.getSpotName());
                intent.putExtra("location", spot.getLocation());
                intent.putExtra("latitude", spot.getLatitude());
                intent.putExtra("longitude", spot.getLongitude());
                intent.putExtra("object_id", spot.getObjectId());
                intent.putExtra("code", spot.getCode());
                intent.putExtra("total", spot.getTotal());
                startActivity(intent);
            }
        });
    }

    private String cleanValue(String value) {
        if (value == null) return "";
        return value.trim().replaceAll("^\"|\"$", "");
    }

    private String[] splitCSVLine(String line) {
        return line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)", -1);
    }

    private boolean isNumeric(String value) {
        try {
            Long.parseLong(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // MapView lifecycle methods
    @Override protected void onResume() { super.onResume(); if (mapView != null) mapView.onResume(); }
    @Override protected void onPause() { super.onPause(); if (mapView != null) mapView.onPause(); }
    @Override protected void onDestroy() { super.onDestroy(); if (mapView != null) mapView.onDestroy(); }
    @Override public void onLowMemory() { super.onLowMemory(); if (mapView != null) mapView.onLowMemory(); }
}