package com.example.smartparkingapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.smartparkingapp.R;
import com.example.smartparkingapp.models.ParkingHistory;

import java.util.List;

public class ParkingHistoryAdapter extends RecyclerView.Adapter<ParkingHistoryAdapter.ParkingHistoryViewHolder> {

    private Context context;
    private List<ParkingHistory> parkingHistoryList;

    public ParkingHistoryAdapter(Context context, List<ParkingHistory> parkingHistoryList) {
        this.context = context;
        this.parkingHistoryList = parkingHistoryList;
    }

    @Override
    public ParkingHistoryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_parking_history, parent, false);
        return new ParkingHistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ParkingHistoryViewHolder holder, int position) {
        ParkingHistory parkingHistory = parkingHistoryList.get(position);

        holder.spotNameTextView.setText(parkingHistory.getSpotName());
        holder.timestampTextView.setText(parkingHistory.getTimestamp());
    }

    @Override
    public int getItemCount() {
        return parkingHistoryList.size();
    }

    // ViewHolder class to hold the views for each item
    public static class ParkingHistoryViewHolder extends RecyclerView.ViewHolder {

        public TextView spotNameTextView;
        public TextView timestampTextView;

        public ParkingHistoryViewHolder(View itemView) {
            super(itemView);
            spotNameTextView = itemView.findViewById(R.id.spot_name);
            timestampTextView = itemView.findViewById(R.id.timestamp);
        }
    }
}