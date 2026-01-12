package org.airline.readers.random;

import lombok.AllArgsConstructor;
import org.airline.model.Flight;
import org.airline.model.Passenger;
import org.airline.readers.FlightReader;
import org.airline.readers.PassengerReader;

import java.util.Random;

@AllArgsConstructor
public class RandomFlightReader implements FlightReader {

    private final static String[] ORIGIN = {
            "Ecuador", "Italia", "Estados Unidos"
    };

    private final static String[] DESTINATION = {
            "Chile", "Guatemala", "México"
    };

    private final static String[] GATE = {
            "C45", "A47", "B12"
    };

    private final Random random;
    private final PassengerReader passengerReader;


    @Override

    public Flight read() {
        int numberFlight = random.nextInt(1, 10);
        Passenger[] passengers = new Passenger[random.nextInt(5)];
        for (int i = 0; i < passengers.length; i++) {
            passengers[i] = passengerReader.read();

        }

        return new Flight(
                numberFlight,
                ORIGIN[random.nextInt(ORIGIN.length)],
                DESTINATION[random.nextInt(DESTINATION.length)],
                GATE[random.nextInt(GATE.length)],
                passengers
        );
    }
}
