package com.example.weather_app.controller;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.cache.Cache;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.weather_app.cache.FileCacheUtil;
import com.example.weather_app.dto.ForecastResponse;
import com.example.weather_app.service.GeoAPIService;
import com.example.weather_app.service.WeatherService;

@RestController
@RequestMapping("/api")
public class ForecastController {

    private final WeatherService weatherService;
    private final GeoAPIService geoAPIService;
    


    public ForecastController(WeatherService weatherService, GeoAPIService geoAPIService) {
        this.weatherService = weatherService;
		this.geoAPIService = geoAPIService;        
    }
    
	/*
	 * @GetMapping("/forecast") public ForecastResponse getForecast(@RequestParam
	 * String address) { String zip = extractZipFromAddress(address); return
	 * weatherService.getForecast(zip); }
	 */


    @GetMapping("/forecast")
	public ForecastResponse getForecast(@RequestParam String address) throws IOException {
		String zip = geoAPIService.extractZipFromAddress(address);
		// Try to read from local file cache
		ForecastResponse cached = FileCacheUtil.readCache(zip);
		if (cached != null) {
			cached.setFromCache(true);
			return cached;
		}

		// Otherwise call the weather API
		ForecastResponse responseFromAPI = weatherService.getForecast(zip);
		responseFromAPI.setFromCache(false);
		// Write to cache for future requests
		FileCacheUtil.writeCache(zip, responseFromAPI);

		return responseFromAPI;
	}
    
    private String extractZipFromAddress(String address) {
        Pattern zipPattern = Pattern.compile("\\b\\d{5}\\b");
        Matcher matcher = zipPattern.matcher(address);
        if (matcher.find()) {
            return matcher.group();
        }
        throw new IllegalArgumentException("ZIP code not found in address");
    }

}

