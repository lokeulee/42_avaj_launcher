package com.ft.avaj.flyables;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.weathers.WeatherEnum;
import com.ft.avaj.weathers.WeatherProvider;

public class Baloon extends Aircraft{

    private WeatherProvider provider = WeatherProvider.getInstance();
    public Baloon(long p_id, String p_name, Coordinates p_coordinates){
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
    
        int longitudeChange = 0;
        int heightChange = 0;
    
        switch (currentWeather) {
            case SUN:
                longitudeChange = 2;
                heightChange = 4;
                break;
    
            case RAIN:
                heightChange = -5;
                break;
    
            case FOG:
                heightChange = -3;
                break;
    
            case SNOW:
                heightChange = -15;
                break;
    
            default:
                System.out.println("Unknown weather condition.");
                return;
        }
    
        Coordinates newCords = Coordinates.newCoordinates(
            this.coordinates.getLongitude() + longitudeChange,
            this.coordinates.getLatitude(),
            this.coordinates.getHeight() + heightChange
        );
    
        this.coordinates = newCords;
        System.out.println("Updated coordinates - Longitude: " + this.coordinates.getLongitude() +
                           ", Latitude: " + this.coordinates.getLatitude() +
                           ", Height: " + this.coordinates.getHeight());
    }
}