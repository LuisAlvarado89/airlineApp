package org.airline.readers.scanner;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.model.Airline;
import org.airline.model.Flight;
import org.airline.readers.AirlineReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class ScannerAirlineReader implements AirlineReader {
    private final Scanner scanner;
    private final ScannerFlightReader scannerFlightReader;

    @Override
    public Airline read() {
        System.out.println("Introduce los datos de la aerolínea");
        System.out.println("Nombre:");
        String name = scanner.nextLine();

        System.out.println("¿Cuántos vuelos tiene?");
        int numFlights = scanner.nextInt();
        scanner.nextLine();

        Flight[] flights = new Flight[numFlights];
        for (int i = 0; i < flights.length; i++) {
            flights[i] = scannerFlightReader.read();
        }
        return new Airline(
                name,
                flights
        );
    }
}
