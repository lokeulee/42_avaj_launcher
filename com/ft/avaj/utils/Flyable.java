package com.ft.avaj.utils;

public abstract class Flyable  {

    protected Object WeatherTower;

    public abstract void updateconditions();
    public void registerTower(WeatherTower p_tower){
        this.WeatherTower = p_tower;
    };

}
