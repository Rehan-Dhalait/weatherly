package com.rehan.weatherapp;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import com.rehan.weatherapp.model.ForecastData;
import com.rehan.weatherapp.model.WeatherData;
import com.rehan.weatherapp.service.WeatherService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

@GetMapping("/weather")
public String weather(@RequestParam String city, Model model) {

    try {

        WeatherData weather = weatherService.getWeather(city);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a")
        .withZone(ZoneId.systemDefault());

        weather.setSunriseFormatted(
        formatter.format(Instant.ofEpochSecond(weather.getSunrise()))
        );

        weather.setSunsetFormatted(
        formatter.format(Instant.ofEpochSecond(weather.getSunset()))
        );

        List<ForecastData> forecast = weatherService.getForecast(city);

        model.addAttribute("weather", weather);
        model.addAttribute("forecast", forecast);

    } catch (Exception e) {

        model.addAttribute("error", "❌ City not found! Please enter a valid city.");

    }

    return "index";
}

@GetMapping("/weather/location")
public String weatherByLocation(
        @RequestParam double lat,
        @RequestParam double lon,
        Model model){

    WeatherData weather =
            weatherService.getWeatherByLocation(lat, lon);

    List<ForecastData> forecast =
            weatherService.getForecast(weather.getCity());

    model.addAttribute("weather", weather);
    model.addAttribute("forecast", forecast);

    return "index";

}
}