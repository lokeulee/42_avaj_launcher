package com.ft.avaj.weathers;

import java.util.Random;

import com.ft.avaj.utils.Coordinates;

public class WeatherProvider {

    private static WeatherProvider instance;
    private String[] weather;

    WeatherProvider(){
        WeatherEnum[] enums = WeatherEnum.values();
        weather = new String[enums.length];

        for (int i = 0; i < enums.length; i++) {
            weather[i] = enums[i].name();
        }
    }

    public static WeatherProvider getInstance() { 
        if (instance == null) {
            instance = new WeatherProvider();
        }
        return instance;
    }

    public String getCurrentWeather(Coordinates p_coordinates)
    {
        Random random = new Random();
        return weather[random.nextInt(weather.length)];
    }
}