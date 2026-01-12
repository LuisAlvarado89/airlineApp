package org.airline;


import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.apps.AirlineApp1;
import org.airline.readers.scanner.ScannerAirlineReader;
import org.airline.readers.scanner.ScannerFlightReader;
import org.airline.readers.scanner.ScannerPassengerReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class AirlineApp1Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScannerPassengerReader scannerPassengerReader = new ScannerPassengerReader(scanner);
        ScannerFlightReader scannerFlightReader = new ScannerFlightReader(scanner, scannerPassengerReader);
        ScannerAirlineReader scannerAirlineReader = new ScannerAirlineReader(scanner, scannerFlightReader);
        AirlineApp1 airlineApp1 = new AirlineApp1(scanner, scannerAirlineReader);
        airlineApp1.run();
    }
}
