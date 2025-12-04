package org.airline.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Flight {
    private int numberFligth;
    private String origin;
    private String destination;
    private String gate;
    private Passenger[] passengers;


    public void showInfo() {
        System.out.println("Número " + numberFligth);
        System.out.println("Origen " + origin);
        System.out.println("Destino " + destination);
        System.out.println("Puerta " + gate);
        System.out.println("Pasajeros:  ");
        int n = 1;

        for (Passenger passenger : passengers) {
            System.out.println("        Pasajero " + n + ":");
            passenger.showInfo();
            n++;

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

    public int getNumberFlight() {
        return numberFligth;
    }
}
