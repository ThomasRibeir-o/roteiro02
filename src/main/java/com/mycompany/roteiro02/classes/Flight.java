/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.roteiro02.classes;

import com.mycompany.roteiro02.classes.managers.Passengers;
import com.mycompany.roteiro02.classes.managers.Schedules;

/**
 *
 * @author thommy
 */
public class Flight {
    private int flightId;
    private String destination;
    private int maxCapacity;
    private Passengers passengersOnFlight;
    private Schedules flightSchedules;
    private String flightStatus;

    public Flight(int flightId, String destination, int maxCapacity, Passengers passengersOnFlight, Schedules flightSchedules, String flightStatus) {
        this.flightId = flightId;
        this.destination = destination;
        this.maxCapacity = maxCapacity;
        this.passengersOnFlight = passengersOnFlight;
        this.flightSchedules = flightSchedules;
        this.flightStatus = flightStatus;
    }

    public Flight() {
        this.flightId = 0;
        this.destination = "";
        this.maxCapacity = 0;
        this.passengersOnFlight = new Passengers();
        this.flightSchedules = new Schedules();
        this.flightStatus = "";
    }
    
    public void changeFlightStatus(String newStatus){
        setFlightStatus(newStatus);
    }
    
    public int passengersSize(){
        return passengersOnFlight.passengersSize();
    }
    
    public void add(Passenger passenger){
        passengersOnFlight.add(passenger);
    }
    
    public boolean remove(Passenger passenger){
        return passengersOnFlight.remove(passenger);
    }
    
    public void remove(int index){
        passengersOnFlight.remove(index);
    }
    
    public boolean remove(String cpf){
        return passengersOnFlight.remove(cpf);
    }
    
    public Passenger search(Passenger passenger){
        return passengersOnFlight.search(passenger);
    }
    
    public Passenger search(int cpf){
        return passengersOnFlight.search(cpf);
    }
    
    public void add(String schedule){
        flightSchedules.add(schedule);
    }
    
    public boolean removeSchedule(String schedule){
        return flightSchedules.remove(schedule);
    }
    
    public void removeScheduleByIndex(int index){
        flightSchedules.remove(index);
    }
    
    public String search(String schedule){
        return flightSchedules.search(schedule);
    }
    
    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public Passengers getPassengersOnFlight() {
        return passengersOnFlight;
    }

    public void setPassengersOnFlight(Passengers passengersOnFlight) {
        this.passengersOnFlight = passengersOnFlight;
    }

    public Schedules getFlightSchedules() {
        return flightSchedules;
    }

    public void setFlightSchedules(Schedules flightSchedules) {
        this.flightSchedules = flightSchedules;
    }

    public String getFlightStatus() {
        return flightStatus;
    }

    public void setFlightStatus(String flightStatus) {
        this.flightStatus = flightStatus;
    }
    
}
