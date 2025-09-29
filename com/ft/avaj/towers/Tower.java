package com.ft.avaj.towers;

import java.util.ArrayList;
import java.util.List;

import com.ft.avaj.flyables.Flyable;

public class Tower {
    
    private List<Flyable> observers;

    protected Tower(){
        this.observers = new ArrayList<>();
    }

    public void register(Flyable p_flyable){
        if(!observers.contains((p_flyable))){
            observers.add(p_flyable);
        }else {
            System.out.println("Observer already registered");
        }
    };

    public void unregister(Flyable p_flyable){
        if(!observers.contains((p_flyable))){
            observers.remove(p_flyable);
        }
        else {
            System.out.println("Observer not registered");
        }
    };

    protected void conditionChanged(){
        for(Flyable observer : observers) {
            observer.updateconditions();
        }
    };
}