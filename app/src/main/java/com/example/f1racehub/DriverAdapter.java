package com.example.f1racehub;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DriverAdapter extends RecyclerView.Adapter<DriverAdapter.ViewHolder> {

    List<Driver> drivers;

    public DriverAdapter(List<Driver> drivers) {
        this.drivers = drivers;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView position, name, points;
        ImageView teamLogo;

        public ViewHolder(View view) {
            super(view);

            position = view.findViewById(R.id.position);
            name = view.findViewById(R.id.driverName);
            points = view.findViewById(R.id.points);
            teamLogo = view.findViewById(R.id.teamLogo);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.driver_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Driver driver = drivers.get(position);

        holder.position.setText(driver.position);
        holder.name.setText(driver.name);
        holder.points.setText(driver.points + " pts");
        holder.teamLogo.setImageResource(driver.teamLogo);
    }

    @Override
    public int getItemCount() {
        return drivers.size();
    }
}