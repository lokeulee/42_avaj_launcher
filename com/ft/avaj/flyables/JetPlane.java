package com.ft.avaj.flyables;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.weathers.WeatherEnum;
import com.ft.avaj.weathers.WeatherProvider;

public class JetPlane extends Aircraft{

    private WeatherProvider provider = WeatherProvider.getInstance();
    private static String type = "JetPlane";
    public JetPlane(long p_id, String p_name, Coordinates p_coordinates){
        super(p_id, p_name, p_coordinates);
    };

    public void updateconditions(){

        String currentWeatherString = provider.getCurrentWeather(this.coordinates);
    
        WeatherEnum currentWeather;
        try {
            currentWeather = WeatherEnum.valueOf(currentWeatherString);
        } catch (IllegalArgumentException e) {
            System.out.println("Unknown weather condition: " + currentWeatherString);
            return;
        }
    
        int heightChange = 0;
        int latitudeChange = 0;
    
        switch (currentWeather) {
            case SUN:
                latitudeChange = 10;
                heightChange = 2;
                System.out.printf("%s#%s(%d) PRAISE THE SUN!! .\n", type, name, id);
                break;
    
            case RAIN:
                latitudeChange = 5;
                System.out.printf("%s#%s(%d) FUCK THE RAIN .\n", type, name, id);
                break;
    
            case FOG:
                latitudeChange = 1;
                System.out.printf("%s#%s(%d) DOESN'T MATTER CAUSE I AM ALREADY BLIND .\n", type, name, id);
                break;
    
            case SNOW:
                heightChange = -7;
                System.out.printf("%s#%s(%d) BRRRRRRRRRRRRRRRRRR .\n", type, name, id);
                break;
    
            default:
                System.out.println("Unknown weather condition.");
                return;
        }
    
        Coordinates newCords = Coordinates.newCoordinates(
            this.coordinates.getLongitude(),
            this.coordinates.getLatitude() + latitudeChange,
            this.coordinates.getHeight() + heightChange
        );
    
        this.coordinates = newCords;
        // System.out.println("Updated coordinates - Longitude: " + this.coordinates.getLongitude() +
        //                    ", Latitude: " + this.coordinates.getLatitude() +
        //                    ", Height: " + this.coordinates.getHeight());
    }
} 