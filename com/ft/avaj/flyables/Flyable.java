package com.ft.avaj.flyables;

import com.ft.avaj.towers.WeatherTower;

public abstract class Flyable  {

    protected WeatherTower WeatherTower;

    public abstract void updateconditions();
    public void registerTower(WeatherTower p_tower){
        this.WeatherTower = p_tower;
        this.WeatherTower.register(this);
        System.out.println("Weather Tower registering");
    };

}
