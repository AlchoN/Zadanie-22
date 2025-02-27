package com.example.weather.model;

import java.util.ArrayList;

import org.antlr.v4.runtime.misc.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Root{
    @NotNull private Coord coord;
    @NotNull private ArrayList<Weather> weather;
    @NotNull private String base;
    @NotNull private Main main;
    @NotNull private int visibility;
    @NotNull private Wind wind;
    @NotNull private Clouds clouds;
    @NotNull private int dt;
    @NotNull private Sys sys;
    @NotNull private int timezone;
    @NotNull private int id;
    @NotNull private String name;
    @NotNull private int cod;
}