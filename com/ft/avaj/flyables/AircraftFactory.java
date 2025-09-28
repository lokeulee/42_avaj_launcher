package com.ft.avaj.flyables;

import com.ft.avaj.utils.Coordinates;

public class AircraftFactory {

    private static AircraftFactory instance;
    private long id;

    public static AircraftFactory getInstance() { 
        if (instance == null) {
            instance = new AircraftFactory();
        }
        return instance;
    }

    public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) {
        id++;
        
        switch (p_type){
            case "Helicopter":
            {
                return new Helicopter(id, p_name, p_coordinates);
            }   
            case "Jetplane":
            {
                return new Jetplane(id, p_name, p_coordinates);
            }
            case "Baloon":
            {
                return new Baloon(id, p_name, p_coordinates);
            }
            default:{
                System.out.println("Invalid Aircraft");
            }
        }
        return null;
    }

}