/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.roteiro02;

import com.mycompany.roteiro02.classes.Airport;
import com.mycompany.roteiro02.classes.Flight;

/**
 *
 * @author thommy
 */
public class Roteiro02 {

    
    Airport Airport = new Airport("Airport Internacional de Brasília", "Brasília");
    Flight Flight1 = new Flight("BR123", "Nova York", 100);
    Passageiro passageiro1 = new Passageiro("João Silva", "12345678900");

    // Adicionando escalas ao Flight
    Flight1.adicionarEscala("Miami");
    Flight1.adicionarEscala("Orlando");

    Airport.adicionarFlight(Flight1);
    Flight1.adicionarPassageiro(passageiro1);
    
    // Passageiro acumula pontos após completar um Flight
    passageiro1.getSistemaFidelidade().adicionarPontos(500);

    // Iniciar Flight
    Airport.iniciarFlight("BR123");

    // Verificar Flights com prejuízo
    System.out.println("Flights com prejuízo:");
    List<Flight> FlightsPrejuizo = Airport.calcularFlightsComPrejuizo();
    for (int i = 0; i < FlightsPrejuizo.size(); i++) {
        System.out.println(FlightsPrejuizo.get(i).getNumeroDoFlight());
    
}
}
