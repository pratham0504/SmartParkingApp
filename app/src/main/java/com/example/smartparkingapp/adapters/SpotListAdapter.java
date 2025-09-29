package com.example.smartparkingapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.smartparkingapp.models.ParkingSpot;
import com.example.smartparkingapp.R;

import java.util.List;

public class SpotListAdapter extends BaseAdapter {

    private Context context;
    private List<ParkingSpot> parkingSpots;

    public SpotListAdapter(Context context, List<ParkingSpot> parkingSpots) {
        this.context = context;
        this.parkingSpots = parkingSpots;
    }

    @Override
    public int getCount() {
        return parkingSpots.size();
    }

    @Override
    public Object getItem(int position) {
        return parkingSpots.get(position);
    }

    @Override
    public long getItemId(int position) {
        try {
            // Assuming objectId is a String and needs to be converted to long
            return Long.parseLong(parkingSpots.get(position).getObjectId());
        } catch (NumberFormatException e) {
            e.printStackTrace();
            // Return a default value or handle the error as needed
            return 0;
        }
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_parking_spot, parent, false);
        }

        ParkingSpot spot = parkingSpots.get(position);

        TextView spotName = convertView.findViewById(R.id.spot_name);
        TextView location = convertView.findViewById(R.id.location);
        TextView status = convertView.findViewById(R.id.status);

        spotName.setText(spot.getSpotName());
        location.setText(spot.getLocation());
        status.setText(spot.getStatus());

        return convertView;
    }
}