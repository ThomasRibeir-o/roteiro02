/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.roteiro02.classes;

import com.mycompany.roteiro02.classes.managers.Flights;

/**
 *
 * @author thommy
 */
public class Airport {
    private String name;
    private String location;
    private Flights flightsOnAirport;

    public Airport(String name, String location, Flights flightsOnAirport) {
        this.name = name;
        this.location = location;
        this.flightsOnAirport = flightsOnAirport;
    }
    
    public Airport() {
        this.name = "";
        this.location = "";
        this.flightsOnAirport = new Flights();
    }
    
    public String lossFlights(){
        StringBuilder lossFlights = new StringBuilder();
        for(Flight f: flightsOnAirport.getFlights()){
            if(f.passengersSize() < 5){
                lossFlights.append("flight id = ").append(f.getFlightId()).append("\n");
            }
        }
        return lossFlights.toString();
    }
    
    public void add(Flight flight){
        flightsOnAirport.add(flight);
    }
    
    public boolean remove(Flight flight){
        return flightsOnAirport.remove(flight);
    }
    
    public void removeFlight(int index){
        flightsOnAirport.removeFlight(index);
    }
    
    public boolean removeFlightById(int id){
        return flightsOnAirport.removeFlightById(id);
    }
    
    public Flight search(Flight flight){
        return flightsOnAirport.search(flight);
    }
    
    public Flight search(int id){
        return flightsOnAirport.search(id);
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Flights getFlightsOnAirport() {
        return flightsOnAirport;
    }

    public void setFlightsOnAirport(Flights flightsOnAirport) {
        this.flightsOnAirport = flightsOnAirport;
    }
    
    
    
    
    
}
