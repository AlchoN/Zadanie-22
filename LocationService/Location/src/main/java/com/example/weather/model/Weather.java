package com.example.weather.model;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Weather {
    @Id
    int id;
    @NonNull private double temp;
    @NonNull private double feels_like;
    @NonNull private double temp_min;
    @NonNull private double temp_max;
    @NonNull private int pressure;
    @NonNull private int humidity;
    @NonNull private int sea_level;
    @NonNull private int grnd_level;

}