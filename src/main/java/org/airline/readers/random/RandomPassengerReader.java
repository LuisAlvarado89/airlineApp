package org.airline.readers.random;

import lombok.AllArgsConstructor;
import org.airline.model.Passenger;
import org.airline.readers.PassengerReader;

import java.util.Random;

@AllArgsConstructor
public class RandomPassengerReader implements PassengerReader {
    private final static String[] NAMES = {
            "Pablo", "Pedro", "Luis", "Erick", "Sofía"
    };
    private final static String[] SURNAME = {
            "Picasso", "Infante", "Alvarado", "Velasquez", "Hinojosa"
    };

    private final Random random;

    @Override
    public Passenger read() {

        String nif = random.nextInt(100000, 99999999) + "X";
        int seat = random.nextInt(1, 150);


        return new Passenger(
                nif,
                NAMES[random.nextInt(NAMES.length)],
                SURNAME[random.nextInt(SURNAME.length)],
                seat
        );
    }
}

