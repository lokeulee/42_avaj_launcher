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
            System.out.println("Registering flyable");
            observers.add(p_flyable);
        }else {
            System.out.println("Observer already registered");
        }
    };

    public void unregister(Flyable p_flyable){
        if(!observers.contains((p_flyable))){
            System.out.println("Removing flyable");
            observers.remove(p_flyable);
        }
        else {
            System.out.println("Observer not registered");
        }
    };

    protected void conditionChanged(){
        System.out.println("ConditionChanged Tower\n");
        for(Flyable observer : observers) {
            System.out.println("Loooopy loop\n");
            observer.updateconditions();
        }
    };
}