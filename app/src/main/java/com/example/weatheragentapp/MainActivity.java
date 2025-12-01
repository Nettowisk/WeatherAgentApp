package com.example.weatheragentapp; // ← MUDE PARA O SEU PACOTE EXATO!!

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText cityEditText;
    private RecyclerView weatherRecyclerView;
    private WeatherArrayAdapter adapter;
    private FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Previsão do Tempo - AgentWeather");
        }

        cityEditText = findViewById(R.id.cityEditText);
        fab = findViewById(R.id.fab);
        weatherRecyclerView = findViewById(R.id.weatherRecyclerView);

        adapter = new WeatherArrayAdapter();
        weatherRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        weatherRecyclerView.setAdapter(adapter);

        cityEditText.setText("Passos,MG,BR");

        fab.setOnClickListener(v -> {
            String city = cityEditText.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(this, "Digite uma cidade", Toast.LENGTH_SHORT).show();
                return;
            }
            new WeatherAsyncTask(this).execute(city);
        });
    }

    public void updateWeatherList(List<Weather> weatherList, String cityName) {
        adapter.setWeatherList(weatherList);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setSubtitle("Previsão para " + cityName);
        }
        Toast.makeText(this, "Previsão atualizada!", Toast.LENGTH_SHORT).show();
    }

    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}