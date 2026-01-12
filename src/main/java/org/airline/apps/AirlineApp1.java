package org.airline.apps;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.model.Airline;
import org.airline.model.Flight;
import org.airline.model.Passenger;
import org.airline.readers.scanner.ScannerAirlineReader;

import java.util.Scanner;

@Data
@AllArgsConstructor

public class AirlineApp1 {
    private final Scanner scanner;
    private final ScannerAirlineReader scannerAirlineReader;

    public void run() {
        Airline airline = scannerAirlineReader.read();
        System.out.println("Número de vuelo");
        int fligthNumber = scanner.nextInt();
        scanner.nextLine();

        Flight flight = airline.findFlight(fligthNumber);
        if (flight != null) {
            System.out.println("Se ha producido un error");
        } else {
            System.out.println("Introduzca su NIF");
            String nif = scanner.nextLine();

            Passenger passenger = flight.findPassenger(nif);
            if (passenger != null) {
                System.out.println("Se ha producido un error");
            } else {
                passenger.showInfo();
                System.out.println("¿ A qué asiento se quiere cambiar al pasajero ?");
                int setNumber = scanner.nextInt();
                scanner.nextLine();
                airline.updateSeatNumber(fligthNumber, nif, setNumber);
                passenger.showInfo();
            }
        }
    }
}
