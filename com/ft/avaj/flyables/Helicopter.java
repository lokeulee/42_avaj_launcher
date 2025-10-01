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
            System.err.println("Unknown weather condition: " + currentWeatherString);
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
                System.err.println("Unknown weather condition.");
                return;
        }

        if ((this.coordinates.getHeight() + heightChange) < 0){
            weatherTower.unregister(this);
            System.out.printf("%s#%s(%d) landing.\n", type, name, id);
        }
    
        Coordinates newCords = Coordinates.newCoordinates(
            this.coordinates.getLongitude() + longitudeChange,
            this.coordinates.getLatitude(),
            this.coordinates.getHeight() + heightChange
        );
    
        this.coordinates = newCords;
    }
}   