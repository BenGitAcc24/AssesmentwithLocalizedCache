package com.example.weather_app.dto;

import lombok.Data;

@Data
public class ForecastResponse {
	private String zipcode;
	private String location;
	private String weather;
	private double high;
	private double low;
	private String date;
	private String summary;
	private boolean fromCache;

	
	  public boolean isFromCache() { return fromCache; } public void
	  setFromCache(boolean fromCache) { this.fromCache = fromCache; }
	  
	  // 👇 Jackson requires this
	    public ForecastResponse() {
	    }

	public ForecastResponse(String zipcode, String location, double high, double low, String weather) {
		this.zipcode = zipcode;
		this.location = location;
		this.high = high;
		this.low = low;
		this.weather = weather;
	}

	public String getZipcode() {
		return zipcode;
	}

	public String getLocation() {
		return location;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public double getHigh() {
		return high;
	}

	public double getLow() {
		return low;
	}

	public String getWeather() {
		return weather;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

}
