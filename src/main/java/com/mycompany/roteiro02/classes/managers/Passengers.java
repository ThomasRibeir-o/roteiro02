/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.roteiro02.classes.managers;

import com.mycompany.roteiro02.classes.Passenger;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author thommy
 */
public class Passengers {
    private List<Passenger> passengers;

    public Passengers() {
        this.passengers = new ArrayList<>();
    }
    
    public void add(Passenger passenger){
        passengers.add(passenger);
    }
    
    public boolean remove(Passenger passenger){
        return passengers.remove(passenger);
    }
    
    public void remove(int index){
        passengers.remove(index);
    }
    
    public boolean remove(String cpf){
        for(Passenger p: passengers){
            if(p.getCpf().equals(cpf)){
                return passengers.remove(p);
            }
        }
        return false;
    }
    
    public Passenger search(Passenger passenger){
        for(Passenger p: passengers){
            if(p.equals(passenger)){
                return p;
            }
        }
        return null;
    }
    
    public Passenger search(int cpf){
        for(Passenger p: passengers){
            if(p.getCpf().equals(cpf)){
                return p;
            }
        }
        return null;
    }
    
    public int passengersSize(){
        return passengers.size();
    }
    
}
