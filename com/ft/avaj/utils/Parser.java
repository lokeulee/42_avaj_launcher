package com.ft.avaj.utils;

import com.ft.avaj.flyables.AircraftFactory;
import com.ft.avaj.flyables.Flyable;
import com.ft.avaj.towers.WeatherTower;
public class Parser {

    public void parse(String data, WeatherTower tower) {
        String[] tokens = data.split(" ");
        
        if (tokens.length != 5) {
            System.err.println("Invalid number of arguments for this line");
        }

        String type = tokens[0];
        String name = tokens[1];
        int longitude = Integer.parseInt(tokens[2]);
        int latitude = Integer.parseInt(tokens[3]);
        int height = Integer.parseInt(tokens[4]);

        if (longitude < 1 || latitude < 1 || height < 1 || height > 100){
            System.err.println("Invalid longitude, latitude or height");
        }

        Coordinates newCords = Coordinates.newCoordinates(
            longitude,
            latitude,
            height
        );
            
        AircraftFactory aircraftFactory = AircraftFactory.getInstance();
        Flyable newFlyable = aircraftFactory.newAircraft(type, name, newCords);
        tower.register(newFlyable);
    }
}