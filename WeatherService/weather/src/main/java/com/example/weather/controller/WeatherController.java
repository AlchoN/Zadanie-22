package com.example.weather.controller;


import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.weather.model.Main;
import com.example.weather.model.Root;



@RestController
public class WeatherController {

    private final ConcurrentHashMap<String, CacheEntry> cache = new ConcurrentHashMap<>();
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    @Value("${appid}")
    private String appId;
    @Value("${url.weather}")
    private String urlWeather;

   /*  @GetMapping("/weather")
    public Main getWeather(@RequestParam String lat, @RequestParam String lon) {
        String cacheKey = lat + ":" + lon;
         CacheEntry cacheEntry = cache.get(cacheKey); 

         if (cacheEntry != null && cacheEntry.isValid()) {
            return cacheEntry.getMain();
        }
        String request = String.format("%s?lat=%s&lon=%s&units=metric&appid=%s", 
													urlWeather, lat, lon, appId);
        Main main = restTemplate.getForObject(request, Main.class);                                     
        saveToCacheIfValid(cacheKey, main); 
       return main;

    } */

    /* private void saveToCacheIfValid(String cacheKey, Main main) {
        if (!isZeroValue(main)) {
            cache.put(cacheKey, new CacheEntry(main));
        }
    }*/
    

    private static class CacheEntry {
        private final Main main;
        private final LocalDateTime timestamp;
        private static final long CACHE_DURATION_MINUTES = 10;

        public CacheEntry(Main main) {
            this.main = main;
            this.timestamp = LocalDateTime.now();
        }

        public Main getMain() {
            return main;
        }

        public boolean isValid() {
            return LocalDateTime.now().isBefore(timestamp.plusMinutes(CACHE_DURATION_MINUTES));
        }
   
}
private boolean isZeroValue(Main main) {
    return main.getTemp() == 0;
} 

@GetMapping("/weather")
    public Main getWeather(@RequestParam String lat, @RequestParam String lon) {
        String cacheKey = lat + ":" + lon;
         CacheEntry cacheEntry = cache.get(cacheKey);
        String request = String.format("%s?lat=%s&lon=%s&units=metric&appid=%s", 
													urlWeather, lat, lon, appId); 
        
        return restTemplate.getForObject(request, Root.class).getMain();
        

    }
}