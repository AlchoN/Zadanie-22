package com.example.weather.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.weather.model.Geodata;
import com.example.weather.model.Weather;
import com.example.weather.repository.GeodataRepository;
import com.example.weather.repository.WeatherRepository;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private GeodataRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private WeatherRepository repositoryWeather;
    
    @GetMapping("/weather")
    public ResponseEntity <?> redirectRequestWeather(@RequestParam String name) {
        Optional<Geodata> geodataOptional = repository.findByName(name);

        if(geodataOptional.isPresent()) {
            Geodata geodata = geodataOptional.get();
        String url = String.format("http://weather/weather?latitude=%f&longitude=%f", geodata.getLatitude(), geodata.getLongitude());
        Weather weather = restTemplate.getForObject(url, Weather.class);
        return ResponseEntity.ok(weather);
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Нет такого: " + name);
        }

    }


    @GetMapping("/name")
    public Optional<Geodata> getLocation(@RequestParam String name) {
        return repository.findByName(name);
    }

    @PostMapping
    public Geodata save(@RequestBody Geodata geodata) {
        return repository.save(geodata);
    }

    @PostMapping("/weather-location")
    public Weather save(@RequestBody Weather weather) {
        return repositoryWeather.save(weather);
    }
    
    @PutMapping
    public Geodata update(@RequestParam String name, @RequestBody Geodata geodata) {
        Geodata existingGeodata = repository.findByName(name).orElseThrow();
        existingGeodata.setLatitude(geodata.getLatitude());
        existingGeodata.setLongitude(geodata.getLongitude());
        existingGeodata.setName(geodata.getName());
        return repository.save(existingGeodata);
    }

    @DeleteMapping
    public void delete(@RequestParam String name) {
        Geodata geodata = repository.findByName(name).orElseThrow();
        repository.delete(geodata);
    }
}