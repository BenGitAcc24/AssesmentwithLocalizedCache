package com.example.weather_app.dto;

import lombok.Data;

@Data
public class CachedWeatherEntry {
	public CachedWeatherEntry() {
    }

    public CachedWeatherEntry(long timestamp, String location, ForecastResponse forecast) {
		this.timestamp = timestamp;
		this.location = location;
		this.forecast = forecast;
	}
	public long getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public ForecastResponse getForecast() {
		return forecast;
	}
	public void setForecast(ForecastResponse forecast) {
		this.forecast = forecast;
	}

	/*
	 * public CachedWeatherEntry(long epochMilli, String location2, ForecastResponse
	 * response) { // TODO Auto-generated constructor stub }
	 */
	private long timestamp;
    private String location;
    private ForecastResponse forecast;

    // constructors, getters, setters
}

