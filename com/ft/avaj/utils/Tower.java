package com.ft.avaj.utils;

import java.util.List;

public class Tower {
    
    private List<Flyable> observers;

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