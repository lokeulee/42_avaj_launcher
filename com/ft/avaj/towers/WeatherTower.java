package com.ft.avaj.towers;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.weathers.WeatherProvider;

public class WeatherTower extends Tower {

    private WeatherProvider provider = WeatherProvider.getInstance();

    public String getWeather(Coordinates p_coordinates){
        return provider.getCurrentWeather(p_coordinates);        
    };

    public void changeWeather(){
        System.out.println("ChangeWeather WeatherTower");
        this.conditionChanged();
    };
    
}
