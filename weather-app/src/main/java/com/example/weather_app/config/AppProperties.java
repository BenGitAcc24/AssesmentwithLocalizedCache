package com.example.weather_app.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app")

public class AppProperties {

	private Cache cache = new Cache();
    private WeatherApi weatherApi = new WeatherApi();

    public static class Cache {
        private String dir;
        private long ttlSeconds;
        // getters/setters
        public String getDir() { return dir; }
        public void setDir(String dir) { this.dir = dir; }
        public long getTtlSeconds() { return ttlSeconds; }
        public void setTtlSeconds(long ttlSeconds) { this.ttlSeconds = ttlSeconds; }
    }
    public static class WeatherApi {
        private String baseUrl;
        private String apiKey;
        public String getBaseUrl() { return baseUrl; }
        public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }
        public String getApiKey() { return apiKey; }
        public void setApiKey(String apiKey) { this.apiKey = apiKey; }
    }

    public Cache getCache() { return cache; }
    public WeatherApi getWeatherApi() { return weatherApi; }
}

