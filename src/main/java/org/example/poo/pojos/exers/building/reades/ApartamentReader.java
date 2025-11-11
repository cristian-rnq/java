package org.example.poo.pojos.exers.building.reades;

import org.example.poo.pojos.exers.building.model.Apartament;
import org.example.poo.pojos.exers.building.model.Owner;

import java.util.Scanner;

public class ApartamentReader {
    private final Scanner scanner;
    private final OwnerReader ownerReader;

    public ApartamentReader(Scanner scanner, OwnerReader ownerReader) {
        this.scanner = scanner;
        this.ownerReader = ownerReader;
    }

    public Apartament read() {
        System.out.println("Planta :");
        int plant = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Puerta :");
        String door = scanner.nextLine();

        System.out.println("¿cuantos propietarios hay?");
        int numOwners = scanner.nextInt();
        scanner.nextLine();
        Owner[] owners = new Owner[numOwners];
        for (int i = 0; i < owners.length; i++) {
            owners[i] = ownerReader.read();
        }
        return new Apartament(
                plant,
                door,
                owners
        );
    }
}
