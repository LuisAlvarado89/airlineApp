package org.airline.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Airline {
    private String name;
    private Flight[] flights;

    public void showFlights() {
        for (Flight flight : flights) {
            flight.showInfo();
        }
    }

    public void showFlightFromOrigin(String origin) {
        for (Flight flight : flights) {
            if (flight.getOrigin().equals(origin)) {
                flight.showInfo();
            }
        }
    }

    public Flight findFlight(int flightNumber) {
        for (Flight flight : flights) {
            if (flight.getNumberFlight() == flightNumber) {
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
        if (flight == null) {
            System.out.println("El vuelo no existe");
            return null;
        } else {
            Passenger passenger = flight.findPassenger(nif);
            if (passenger == null) {
                System.out.println("El pasajero no está registrado en el vuelo");
                return null;
            } else {
                return passenger.getSeat();
            }
        }
    }

    public void updateSeatNumber(int flightNumber, String nif, int seatNumber) {
        Flight flight = findFlight(flightNumber);
        if (flight == null) {
            System.out.println("Parece que el vuelo que buscas no existe");
        } else {
            Passenger passenger = flight.findPassenger(nif);
            if (passenger == null) {
                System.out.println("Parece que el pasajero que buscas en este vuelo no existe");
            } else {
                passenger.setSeat(seatNumber);
                System.out.println("ACTUALIZADO!!");
            }
        }
    }
}

    






