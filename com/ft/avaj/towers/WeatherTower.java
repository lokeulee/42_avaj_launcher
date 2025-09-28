package com.ft.avaj.utils;

public class WeatherTower extends Tower {

    private WeatherProvider provider = WeatherProvider.getInstance();

    public String getWeather(Coordinates p_coordinates){
        return provider.getCurrentWeather(p_coordinates);        
    };

    public void changeWeather(){
        this.conditionChanged();
    };
    
}
