package org.airline.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Objects;

@Data
@AllArgsConstructor
public class Passenger {
    private String nif;
    private String name;
    private String surname;
    private int seat;

    public void showInfo() {
        System.out.println("DNI " + nif);
        System.out.println("Nombre " + name);
        System.out.println("Apellido " + surname);
        System.out.println("Asiento " + seat);

        }
    }







