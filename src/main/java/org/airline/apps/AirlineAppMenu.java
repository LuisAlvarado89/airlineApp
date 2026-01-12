package org.airline.apps;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.model.Airline;
import org.airline.readers.scanner.ScannerAirlineReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class AirlineAppMenu {
    private final Scanner scanner;
    private final ScannerAirlineReader scannerAirlineReader;

    private int chooseOption() {
        int option;
        System.out.println("Elija una opción");
        System.out.println("1. Muestra todos los Vuelos");
        System.out.println("2. Vuelos Origen");
        System.out.println("3. Vuelos de un Pasajero");
        System.out.println("4. Asiento de Pasajero");
        System.out.println("5. Cambiar Asiento Pasajero");
        System.out.println("6. Salir. . .");
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }


    public void run() {
        Airline airline = scannerAirlineReader.read();
        int option;


        do {

            option = chooseOption();
            if (option == 1) {
                showFlights(airline);
            } else if (option == 2) {
                showFlightFromOrigin(airline);
            } else if (option == 3) {
                showPassengerFlights(airline);
            } else if (option == 4) {
                showPassengerSeat(airline);
            } else if (option == 5) {
                changeSeat(airline);
            } else if (option == 6) {
                System.out.println("Opción no valida");

            }
        }
        while (option != 6);

    }

    public void showFlights(Airline airline) {
        airline.showFlights();
    }

    public void showFlightFromOrigin(Airline airline) {
        System.out.println("Origen del vuelo?");
        String origin = scanner.nextLine();
        airline.showFlightFromOrigin(origin);

    }

    public void showPassengerFlights(Airline airline) {
        System.out.println("Introduzca su Nif");
        String nif = scanner.nextLine();
        airline.showPassengerFlights(nif);
    }

    public void showPassengerSeat(Airline airline) {
        System.out.println("Número de vuelo");
        int flightNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Introduzca su Nif");
        String nif = scanner.nextLine();
        int seat = airline.getPassengerSeat(flightNumber, nif);
        airline.findFlight(flightNumber).findPassenger(nif);
        System.out.println("Su asiento es: " + seat);
    }

    public void changeSeat(Airline airline) {
        System.out.println("Cual es el número del vuelo");
        int flightNumber = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Cual es su nif?");
        String nif = scanner.nextLine();
        airline.findFlight(flightNumber).findPassenger(nif).showInfo();
        System.out.println("A que asiento se desea cambiar");
        int seat = scanner.nextInt();
        scanner.nextLine();
        airline.updateSeatNumber(flightNumber, nif, seat);


    }

}



