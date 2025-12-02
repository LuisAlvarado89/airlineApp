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
        for (Flight flight : flights) {
            flight.showInfo();

        }
    }

    public void showFlightsFromOrigin(String origin) {
        System.out.println("Vuelo con origen: ");
        for (Flight fligth : flights) {
            if (fligth.getOrigin().equals(origin)) {
                fligth.showInfo();
            }
        }

    }

    public Flight findFlight(int flightNumber) {
        for (Flight flight : flights) {
            if (flight.getNumberFligth() == flightNumber) {
                return flight;
            }
        }
        return null;
    }

    public void showPassengerFlights(String nif) {
        for (Flight flight : flights) {
            if (flight.hasPassenger(nif)) {
                flight.showInfo();
            }
        }
    }

    public Integer getPassengerSeat(int flightNumber, String nif) {
        Flight flight = findFlight(flightNumber);
        if (flight != null) {
            Passenger passenger = flight.findPassenger(nif);
            if (passenger != null) {
                return passenger.getSeat();
            }
        }
        return null;
    }

    public void updateSeatNumber(int flightNumber, String nif, int seatNumber) {
        Flight flight = findFlight(flightNumber);
        if (flight != null) {
            Passenger passenger = flight.findPassenger(nif);
            if (passenger != null) {
                passenger.setSeat(seatNumber);
            } else {
                System.out.println("No se ha encontrado el pasajero" + nif);
            }
        } else {
            System.out.println("No se ha encontrado el vuelo" + flightNumber);
        }
    }
}





