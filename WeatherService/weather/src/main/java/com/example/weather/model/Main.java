package com.example.weather.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.micrometer.common.lang.NonNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class Main{
   @JsonProperty @NonNull private double temp;
   @JsonProperty @NonNull private double feels_like;
   @JsonProperty @NonNull private double temp_min;
   @JsonProperty @NonNull private double temp_max;
   @JsonProperty @NonNull private int pressure;
   @JsonProperty @NonNull private int humidity;
   @JsonProperty @NonNull private int sea_level;
   @JsonProperty @NonNull private int grnd_level;
}