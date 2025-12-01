package com.example.weatheragentapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class WeatherArrayAdapter extends RecyclerView.Adapter<WeatherArrayAdapter.WeatherViewHolder> {

    private final List<Weather> weatherList = new ArrayList<>();

    public void setWeatherList(List<Weather> newList) {
        weatherList.clear();
        weatherList.addAll(newList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public WeatherViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.weather_item, parent, false);
        return new WeatherViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WeatherViewHolder holder, int position) {
        Weather weather = weatherList.get(position);

        holder.iconTextView.setText(weather.getIcon());

        holder.dateTextView.setText(formatDate(weather.getDate()));

        holder.descriptionTextView.setText(weather.getDescription());

        holder.tempTextView.setText(
                String.format(Locale.getDefault(), "%.0f° - %.0f°",
                        weather.getMinTempC(), weather.getMaxTempC())
        );

        holder.humidityTextView.setText(
                String.format(Locale.getDefault(), "Umidade: %.0f%%",
                        weather.getHumidity() * 100)
        );
    }

    private String formatDate(String dateStr) {
        try {
            SimpleDateFormat input = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date date = input.parse(dateStr);
            SimpleDateFormat output = new SimpleDateFormat("EEEE, dd/MM", new Locale("pt", "BR"));
            return output.format(date);
        } catch (Exception e) {
            return dateStr; // fallback
        }
    }

    @Override
    public int getItemCount() {
        return weatherList.size();
    }

    static class WeatherViewHolder extends RecyclerView.ViewHolder {
        TextView iconTextView;
        TextView dateTextView;
        TextView descriptionTextView;
        TextView tempTextView;
        TextView humidityTextView;

        WeatherViewHolder(View itemView) {
            super(itemView);
            iconTextView = itemView.findViewById(R.id.iconTextView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            descriptionTextView = itemView.findViewById(R.id.descriptionTextView);
            tempTextView = itemView.findViewById(R.id.tempTextView);
            humidityTextView = itemView.findViewById(R.id.humidityTextView);
        }
    }
}