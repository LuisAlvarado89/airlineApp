package org.airline.readers;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.apps.AirlineAppMenu;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class AirlineAppMenuMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PassengerReader passengerReader = new PassengerReader(scanner);
        FlightReader flightReader = new FlightReader(scanner, passengerReader);
        AirlineReader airlineReader = new AirlineReader(scanner, flightReader);
        AirlineAppMenu airlineAppMenu = new AirlineAppMenu(scanner, airlineReader);
        airlineAppMenu.run();
    }
}
