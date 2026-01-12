package org.airline.readers.scanner;

import org.airline.model.Flight;
import org.airline.model.Passenger;
import org.airline.readers.FlightReader;

import java.util.Scanner;

public class ScannerFlightReader implements FlightReader {
    private final Scanner scanner;
    private final ScannerPassengerReader scannerPassengerReader;

    public ScannerFlightReader(Scanner scanner, ScannerPassengerReader scannerPassengerReader) {
        this.scanner = scanner;
        this.scannerPassengerReader = scannerPassengerReader;
    }
    @Override
    public Flight read() {
        System.out.println("Introduce los datos del vuelo");
        System.out.println("Número de vuelo:");
        int numFlight = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Origen:");
        String origin = scanner.nextLine();
        System.out.println("Destino:");
        String destination = scanner.nextLine();
        System.out.println("Puerta:");
        String gate = scanner.nextLine();
        System.out.println("¿Cuántos pasajeros tiene?");
        int numPassengers = scanner.nextInt();
        scanner.nextLine();
        Passenger[] passengers = new Passenger[numPassengers];
        for (int i = 0; i < passengers.length; i++) {
            passengers[i] = scannerPassengerReader.read();

        }
        return new Flight(numFlight, origin, destination, gate, passengers);
    }
}
