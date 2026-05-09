/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.roteiro02.classes.managers;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author thommy
 */
public class Schedules {
    private List<String> schedules;

    public Schedules() {
        this.schedules = new ArrayList<>();
    }
    
    public void add(String schedule){
        schedules.add(schedule);
    }
    
    public boolean remove(String schedule){
        return schedules.remove(schedule);
    }
    
    public void remove(int index){
        schedules.remove(index);
    }
    
    public String search(String schedule){
        for(String s: schedules){
            if(s.equals(schedule)){
                return s;
            }
        }
        return null;
    }
}
