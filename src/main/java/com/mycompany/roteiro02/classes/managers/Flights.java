/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.roteiro02.classes.managers;

import com.mycompany.roteiro02.classes.Flight;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author thommy
 */
public class Flights {
    private List<Flight> flights;
    
    public Flights() {
        this.flights = new ArrayList<>();
    }
    
    public void add(Flight flight){
        flights.add(flight);
    }
    
    public boolean remove(Flight flight){
        return flights.remove(flight);
    }
    
    public void removeFlight(int index){
        flights.remove(index);
    }
    
    public boolean removeFlightById(int id){
        for(Flight f: flights){
            if(f.getFlightId() == id){
                flights.remove(f);
                return true;
            }
        }
        return false;
    }
    
    public Flight search(Flight flight){
        for(Flight f: flights){
            if(f.equals(flight)){
                return f;
            }
        }
        return null;
    }
    
    public Flight search(int id){
        for(Flight f: flights){
            if(f.getFlightId() == id){
                return f;
            }
        }
        return null;
    }

    public List<Flight> getFlights() {
        return flights;
    }
    
}
