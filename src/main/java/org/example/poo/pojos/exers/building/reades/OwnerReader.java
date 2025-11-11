package org.example.poo.pojos.exers.building.reades;

import org.example.poo.pojos.exers.building.model.Owner;

import java.util.Scanner;

public class OwnerReader {
    private final Scanner scanner;

    public OwnerReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Owner read() {
        System.out.println("Nif: ");
        String nif = scanner.nextLine();

        System.out.println("Nombre: ");
        String name = scanner.nextLine();

        System.out.println("Apellido: ");
        String surname = scanner.nextLine();

        return new Owner(
                nif,
                name,
                surname
        );
    }

}
