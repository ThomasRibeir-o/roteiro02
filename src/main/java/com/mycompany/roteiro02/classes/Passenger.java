/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.roteiro02.classes;

/**
 *
 * @author thommy
 */
public class Passenger {
    private String cpf;
    private String name;

    public Passenger(String cpf, String name) {
        this.cpf = cpf;
        this.name = name;
    }

    public Passenger() {
        this.cpf = "";
        this.name = "";
    }
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
}
