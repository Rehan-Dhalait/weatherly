package com.rehan.weatherapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.rehan.weatherapp.model.ForecastData;
import com.rehan.weatherapp.model.WeatherData;

import org.json.JSONObject;
import org.json.JSONArray;

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    public String getApiKey() {
        return apiKey;
    }

    // ---------------- CURRENT WEATHER ----------------

    public WeatherData getWeather(String city) {
        

        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city
                + "&appid="
                + apiKey
                + "&units=metric";

        RestTemplate restTemplate = new RestTemplate();

        String response = restTemplate.getForObject(url, String.class);

        JSONObject json = new JSONObject(response);

        WeatherData data = new WeatherData();

        data.setCity(json.getString("name"));
        data.setTemperature(json.getJSONObject("main").getDouble("temp"));

data.setVisibility(
    json.getInt("visibility") / 1000);

        data.setHumidity(json.getJSONObject("main").getInt("humidity"));

data.setFeelsLike(
            json.getJSONObject("main").getDouble("feels_like"));

    data.setPressure(
            json.getJSONObject("main").getInt("pressure"));

    data.setSunrise(
            json.getJSONObject("sys").getLong("sunrise"));

    data.setSunset(
            json.getJSONObject("sys").getLong("sunset"));

        data.setDescription(
                json.getJSONArray("weather")
                        .getJSONObject(0)
                        .getString("description"));

        data.setMain(
                json.getJSONArray("weather")
                        .getJSONObject(0)
                        .getString("main"));

        data.setIcon(
                json.getJSONArray("weather")
                        .getJSONObject(0)
                        .getString("icon"));

        data.setWindSpeed(
                json.getJSONObject("wind")
                        .getDouble("speed"));

        return data;
    }

    // ---------------- FORECAST ----------------

    public List<ForecastData> getForecast(String city) {

        List<ForecastData> forecastList = new ArrayList<>();

        String url = "https://api.openweathermap.org/data/2.5/forecast?q="
                + city
                + "&appid="
                + apiKey
                + "&units=metric";

        RestTemplate restTemplate = new RestTemplate();

        String response = restTemplate.getForObject(url, String.class);

        JSONObject json = new JSONObject(response);

        JSONArray list = json.getJSONArray("list");

        for (int i = 0; i < 5; i++) {

            JSONObject item = list.getJSONObject(i);

            ForecastData data = new ForecastData();

         String dateTime = item.getString("dt_txt");

        LocalDateTime dt = LocalDateTime.parse(
        dateTime,
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        String formattedDate = dt.format(
        DateTimeFormatter.ofPattern("dd MMM"));

        String formattedTime = dt.format(
        DateTimeFormatter.ofPattern("hh:mm a"));

        data.setDate(formattedDate + "<br>" + formattedTime);

            data.setTemperature(
                    item.getJSONObject("main").getDouble("temp"));

            data.setDescription(
                    item.getJSONArray("weather")
                            .getJSONObject(0)
                            .getString("description"));

            data.setIcon(
                    item.getJSONArray("weather")
                            .getJSONObject(0)
                            .getString("icon"));

            forecastList.add(data);
        }

        return forecastList;
    }

    public WeatherData getWeatherByLocation(double lat, double lon) {

    String url = "https://api.openweathermap.org/data/2.5/weather?lat="
            + lat
            + "&lon="
            + lon
            + "&appid="
            + apiKey
            + "&units=metric";

    RestTemplate restTemplate = new RestTemplate();

    String response = restTemplate.getForObject(url, String.class);

    JSONObject json = new JSONObject(response);

    WeatherData data = new WeatherData();

    data.setCity(json.getString("name"));
    data.setTemperature(json.getJSONObject("main").getDouble("temp"));
    data.setHumidity(json.getJSONObject("main").getInt("humidity"));
    data.setFeelsLike(json.getJSONObject("main").getDouble("feels_like"));
    data.setPressure(json.getJSONObject("main").getInt("pressure"));
    data.setVisibility(json.getInt("visibility") / 1000);

    data.setDescription(
            json.getJSONArray("weather")
                    .getJSONObject(0)
                    .getString("description"));

    data.setMain(
            json.getJSONArray("weather")
                    .getJSONObject(0)
                    .getString("main"));

    data.setIcon(
            json.getJSONArray("weather")
                    .getJSONObject(0)
                    .getString("icon"));

    data.setWindSpeed(
            json.getJSONObject("wind")
                    .getDouble("speed"));

    data.setSunrise(
            json.getJSONObject("sys")
                    .getLong("sunrise"));

    data.setSunset(
            json.getJSONObject("sys")
                    .getLong("sunset"));

    return data;
}
}