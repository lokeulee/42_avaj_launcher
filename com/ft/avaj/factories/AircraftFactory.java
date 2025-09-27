package com.ft.avaj.factories;


import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.BiFunction;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.utils.Flyable;

public class AircraftFactory {

    private static AircraftFactory instance;

    private AircraftFactory() {}
    private static final Random randomNumber = new Random();
    private static final Map<String, BiFunction<Integer, String, Flyable>> aircraftMap = new HashMap<>();

    public static AircraftFactory getInstance() { 
        if (instance == null) {
            instance = new AircraftFactory();
        }
        return instance;
    }

    public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) {
        BiFunction<Integer, String, Flyable> aircraftConstructor = aircraftMap.get(p_type.toLowerCase());

        if (aircraftConstructor != null) {
            int randomInt = randomNumber.nextInt();
            return aircraftConstructor.apply(randomInt, p_name);
        } else {
            return null;
        }
    }

}