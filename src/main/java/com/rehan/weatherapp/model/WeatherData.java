package com.rehan.weatherapp.model;

public class WeatherData {

    private String city;
    private double temperature;
    private int humidity;
    private String description;
    private double windSpeed;
    private String icon;        //for only icon 

    private String main;       //background color change
    
    private String sunriseFormatted;
    public String getSunriseFormatted() {
        return sunriseFormatted;
    }

    public void setSunriseFormatted(String sunriseFormatted) {
        this.sunriseFormatted = sunriseFormatted;
    }

    public String getSunsetFormatted() {
        return sunsetFormatted;
    }

    public void setSunsetFormatted(String sunsetFormatted) {
        this.sunsetFormatted = sunsetFormatted;
    }

    private String sunsetFormatted;


    public int getVisibility() {
        return visibility;
    }

    public void setVisibility(int visibility) {
        this.visibility = visibility;
    }

    private int visibility;

    private double feelsLike;
    public double getFeelsLike() {
        return feelsLike;
    }

    public void setFeelsLike(double feelsLike) {
        this.feelsLike = feelsLike;
    }

    public int getPressure() {
        return pressure;
    }

    public void setPressure(int pressure) {
        this.pressure = pressure;
    }

    public long getSunrise() {
        return sunrise;
    }

    public void setSunrise(long sunrise) {
        this.sunrise = sunrise;
    }

    public long getSunset() {
        return sunset;
    }

    public void setSunset(long sunset) {
        this.sunset = sunset;
    }

    private int pressure;
    private long sunrise;
    private long sunset;

    public String getMain() {   // getter
        return main;
    }

    public void setMain(String main) {  //setter
        this.main = main;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

}
