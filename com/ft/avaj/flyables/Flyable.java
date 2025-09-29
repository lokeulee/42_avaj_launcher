package com.ft.avaj.flyables;

import com.ft.avaj.towers.WeatherTower;

public abstract class Flyable  {

    protected WeatherTower weatherTower;

    public abstract void updateconditions();
    public void registerTower(WeatherTower p_tower){
        this.weatherTower = p_tower;
        this.weatherTower.register(this);
    };

}
