package org.airline.readers.scanner;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airline.model.Passenger;
import org.airline.readers.PassengerReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class ScannerPassengerReader implements PassengerReader {
    private final Scanner scanner;

    @Override
    public Passenger read() {
        System.out.println("Introduce los datos del pasajero");

        System.out.println("NIF:");
        String nif = scanner.nextLine();

        System.out.println("Nombre:");
        String name = scanner.nextLine();

        System.out.println("Apellidos:");
        String surname = scanner.nextLine();

        System.out.println("Asiento:");
        int seatNumber = scanner.nextInt();
        scanner.nextLine();

        return new Passenger(
                nif,
                name,
                surname,
                seatNumber);
    }
}
