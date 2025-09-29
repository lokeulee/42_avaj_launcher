package com.ft.avaj.flyables;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.weathers.WeatherEnum;
import com.ft.avaj.weathers.WeatherProvider;

public class Baloon extends Aircraft{

    private WeatherProvider provider = WeatherProvider.getInstance();
    private static String type = "Baloon";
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
                System.out.printf("%s#%s(%d) IT'S BLOOODY FUGGING HOT .\n", type, name, id);
                break;
    
            case RAIN:
                heightChange = -5;
                System.out.printf("%s#%s(%d) FUCK ME, IT'S RAINING.\n", type, name, id);
                break;

            case FOG:
                heightChange = -3;
                System.out.printf("%s#%s(%d) I CAN'T SEE SHIT WTF\n", type, name, id);
                break;
    
            case SNOW:
                heightChange = -15;
                System.out.printf("%s#%s(%d) WHY ON FUCKS IS IT SNOWING? WE ARE IN MALAYSIA AREN'T WE?\n", type, name, id);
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
        // System.out.println("Updated coordinates - Longitude: " + this.coordinates.getLongitude() +
        //                    ", Latitude: " + this.coordinates.getLatitude() +
        //                    ", Height: " + this.coordinates.getHeight());
    }
}