package com.example.weather.model;

import io.micrometer.common.lang.NonNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Main{
   @NonNull private double temp;
   @NonNull private double feels_like;
   @NonNull private double temp_min;
   @NonNull private double temp_max;
    @NonNull private int pressure;
    @NonNull private int humidity;
    @NonNull private int sea_level;
    @NonNull private int grnd_level;
}