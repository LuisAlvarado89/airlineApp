package org.airline.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Arrays;
import java.util.Objects;

@Data
@AllArgsConstructor
public class Flight {
    private int number;
    private String origin;
    private String destination;
    private String gate;
    private Passenger[] passengers;

    public void showInfo() {
        System.out.println("Número " + number);
        System.out.println("Origen " + origin);
        System.out.println("Destino " + destination);
        System.out.println("Puerta " + gate);
        System.out.println("Pasajeros:  ");

        for (Passenger passenger : passengers) {
            passenger.showInfo();

        }
    }

    public boolean hasPassenger(String nif) {
        for (Passenger passenger : passengers) {
            if (passenger.getNif().equals(nif)) {
                return true;
            }
        }
        return false;

    }

    public Passenger findPassenger(String nif) {

        for (Passenger passenger : passengers) {
            if (passenger.getNif().equals(nif)) {
                return passenger;
            }
        }
        return null;
    }
}
