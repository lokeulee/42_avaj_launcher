package com.ft.avaj.flyables;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.weathers.WeatherEnum;
import com.ft.avaj.weathers.WeatherProvider;

public class JetPlane extends Aircraft{

    private WeatherProvider provider = WeatherProvider.getInstance();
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
                break;
    
            case RAIN:
                latitudeChange = 5;
                break;
    
            case FOG:
                latitudeChange = 1;
                break;
    
            case SNOW:
                heightChange = -7;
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
        System.out.println("Updated coordinates - Longitude: " + this.coordinates.getLongitude() +
                           ", Latitude: " + this.coordinates.getLatitude() +
                           ", Height: " + this.coordinates.getHeight());
    }
} 