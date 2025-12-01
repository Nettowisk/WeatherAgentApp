package com.example.weatheragentapp;

import android.os.AsyncTask;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

public class WeatherAsyncTask extends AsyncTask<String, Void, String> {

    private final MainActivity activity;
    private Exception exception = null;

    public WeatherAsyncTask(MainActivity activity) {
        this.activity = activity;
    }

    @Override
    protected String doInBackground(String... params) {
        String city = params[0];

        try {
            String baseUrl = "http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather";
            String appid = "AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6";
            String encodedCity = URLEncoder.encode(city, "UTF-8");
            String urlString = baseUrl + "?city=" + encodedCity + "&days=7&APPID=" + appid;

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);
            conn.setRequestProperty("Accept", "*/*");

            int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                return response.toString();
            } else {
                return "Erro HTTP: " + responseCode;
            }

        } catch (Exception e) {
            exception = e;
            return null;
        }
    }

    @Override
    protected void onPostExecute(String result) {
        if (exception != null) {
            activity.showError("Erro de conexão: " + exception.getMessage());
            Log.e("WeatherApp", "Erro na requisição", exception);
            return;
        }

        if (result == null || result.contains("Erro HTTP")) {
            activity.showError("Cidade não encontrada ou erro na API. Verifique o formato: Cidade,Estado,País");
            return;
        }

        try {
            JSONObject json = new JSONObject(result);
            String cityName = json.getString("city");
            JSONArray daysArray = json.getJSONArray("days");

            List<Weather> weatherList = new ArrayList<>();

            for (int i = 0; i < daysArray.length(); i++) {
                JSONObject day = daysArray.getJSONObject(i);
                Weather w = new Weather();
                w.setDate(day.getString("date"));
                w.setMinTempC(day.getDouble("minTempC"));
                w.setMaxTempC(day.getDouble("maxTempC"));
                w.setDescription(day.getString("description"));
                w.setHumidity(day.getDouble("humidity"));
                w.setIcon(day.getString("icon"));
                weatherList.add(w);
            }

            activity.updateWeatherList(weatherList, cityName);

        } catch (Exception e) {
            activity.showError("Erro ao processar os dados da previsão");
            Log.e("WeatherApp", "Erro no JSON", e);
        }
    }
}