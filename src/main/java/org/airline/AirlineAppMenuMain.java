package org.airline;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.apps.AirlineAppMenu;
import org.airline.readers.scanner.ScannerAirlineReader;
import org.airline.readers.scanner.ScannerFlightReader;
import org.airline.readers.scanner.ScannerPassengerReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class AirlineAppMenuMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScannerPassengerReader scannerPassengerReader = new ScannerPassengerReader(scanner);
        ScannerFlightReader scannerFlightReader = new ScannerFlightReader(scanner, scannerPassengerReader);
        ScannerAirlineReader scannerAirlineReader = new ScannerAirlineReader(scanner, scannerFlightReader);
        AirlineAppMenu airlineAppMenu = new AirlineAppMenu(scanner, scannerAirlineReader);
        airlineAppMenu.run();
    }
}
