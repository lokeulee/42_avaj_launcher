package com.ft.avaj.flyables;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.weathers.WeatherEnum;
import com.ft.avaj.weathers.WeatherProvider;

public class Helicopter extends Aircraft{

    private WeatherProvider provider = WeatherProvider.getInstance();
    private static String type = "Helicopter";
    public Helicopter(long p_id, String p_name, Coordinates p_coordinates){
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
                longitudeChange = 10;
                heightChange = 2;
                System.out.printf("%s#%s(%d) HHHHHHHHHHOOOOTTT .\n", type, name, id);
                break;
    
            case RAIN:
                longitudeChange = 5;
                System.out.printf("%s#%s(%d) RAAAAAINNNNNNNNN .\n", type, name, id);
                break;
    
            case FOG:
                longitudeChange = 1;
                System.out.printf("%s#%s(%d) FOOOOGGGGGGG .\n", type, name, id);
                break;
    
            case SNOW:
                heightChange = -12;
                System.out.printf("%s#%s(%d) SNOWWWWWWWWW .\n", type, name, id);
                break;
    
            default:
                System.out.println("Unknown weather condition.");
                return;
        }
    
        // Create new coordinates with the adjusted values
        Coordinates newCords = Coordinates.newCoordinates(
            this.coordinates.getLongitude() + longitudeChange,
            this.coordinates.getLatitude(),
            this.coordinates.getHeight() + heightChange
        );
    
        // Update the coordinates of the helicopter
        this.coordinates = newCords;
    
        // Output the updated coordinates
        System.out.println("Updated coordinates - Longitude: " + this.coordinates.getLongitude() +
                           ", Latitude: " + this.coordinates.getLatitude() +
                           ", Height: " + this.coordinates.getHeight());
    }
}   