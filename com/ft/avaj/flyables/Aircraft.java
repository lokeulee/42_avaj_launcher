package com.ft.avaj.flyables;

import com.ft.avaj.towers.WeatherTower;
import com.ft.avaj.utils.Coordinates;

public class Aircraft extends Flyable{
    protected long id;
    protected String name;
    protected WeatherTower weatherTower;
    Coordinates coordinates;
    
    protected Aircraft(long p_id, String p_name, Coordinates p_coordinates){
        this.id = p_id;
        this.name = p_name;
        this.coordinates = p_coordinates;
        weatherTower = new WeatherTower();
    }

    public void updateconditions(){
        System.out.println("Updating aircraft conditions...");
    }
}
