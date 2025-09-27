package com.ft.avaj.flyables;

import com.ft.avaj.utils.Coordinates;
import com.ft.avaj.utils.Flyable;

public class Aircraft extends Flyable{
    protected long id;
    protected String name;
    Coordinates coordinates;
    
    
    protected Aircraft(long p_id, String p_name, Coordinates p_coordinates){
        this.id = p_id;
        this.name = p_name;
        this.coordinates = p_coordinates; 
    }

    public void updateconditions(){
        System.out.println("Updating aircraft conditions...");
    }
}
