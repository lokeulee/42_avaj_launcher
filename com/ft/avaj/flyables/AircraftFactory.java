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
        
        switch (p_type) {
            case "Helicopter": {
                System.out.printf("Tower says: Helicopter#%s(%d) registered to weather tower.%n", p_name, id);
                return new Helicopter(id, p_name, p_coordinates);
            }
            case "JetPlane": {
                System.out.printf("Tower says: JetPlane#%s(%d) registered to weather tower.%n", p_name, id);
                return new JetPlane(id, p_name, p_coordinates);
            }
            case "Baloon": {
                System.out.printf("Tower says: Balloon#%s(%d) registered to weather tower.%n", p_name, id);
                return new Baloon(id, p_name, p_coordinates);
            }
            default: {
                System.out.printf("Invalid Aircraft: %s%n", p_type);
            }
        }
        return null;
    }

}