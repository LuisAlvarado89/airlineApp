package org.airline.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Arrays;
import java.util.Objects;

@Data
@AllArgsConstructor
public class Airline {
    private String name;
    private Flight[] flights;


    public void showInfo() {
        System.out.println("Aerolínea " + name + ".Vuelos: ");
        for (var flight : flights) {
            flight.showInfo();

        }
    }
    public void findFlight(int flightNumber){

    }
}

