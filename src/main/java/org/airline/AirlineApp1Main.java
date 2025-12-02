package org.airline;


import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.apps.AirlineApp1;
import org.airline.readers.AirlineReader;
import org.airline.readers.FlightReader;
import org.airline.readers.PassengerReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class AirlineApp1Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PassengerReader passengerReader = new PassengerReader(scanner);
        FlightReader flightReader = new FlightReader(scanner, passengerReader);
        AirlineReader airlineReader = new AirlineReader(scanner, flightReader);
        AirlineApp1 airlineApp1 = new AirlineApp1(scanner, airlineReader);
        airlineApp1.run();
    }
}
