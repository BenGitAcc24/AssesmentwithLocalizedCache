package com.example.weather_app.cache;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.util.Date;

import com.example.weather_app.dto.CachedWeatherEntry;
import com.example.weather_app.dto.ForecastResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
//import com.github.benmanes.caffeine.cache.Policy.CacheEntry;

public class FileCacheUtil {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final String CACHE_DIR = "cache";
    private static final long TTL_MILLIS = 30 * 60 * 1000; // 30 minutes

    public static void writeCache(String location, ForecastResponse response) throws IOException {
        File dir = new File(CACHE_DIR);
        if (!dir.exists()) dir.mkdirs();
        Date currentDate = new Date();
        CachedWeatherEntry entry = new CachedWeatherEntry(currentDate.getTime(),location,response);
        mapper.writeValue(new File(dir, "forecast-" + location + ".json"), entry);
    }

    public static ForecastResponse readCache(String location) throws IOException {
        File file = new File(CACHE_DIR, "forecast-" + location + ".json");
        if (!file.exists()) return null;

        CachedWeatherEntry entry = mapper.readValue(file, CachedWeatherEntry.class);
        long age = Instant.now().toEpochMilli() - entry.getTimestamp();
        if (age > TTL_MILLIS) {
            file.delete(); // invalidate expired cache
            return null;
        }
        return entry.getForecast();
    }
}
