package com.ft.avaj.utils;

public abstract class Flyable  {

    protected WeatherTower WeatherTower;

    public abstract void updateconditions();
    public void registerTower(WeatherTower p_tower){
        this.WeatherTower = p_tower;
        this.WeatherTower.register(this);
    };

}
