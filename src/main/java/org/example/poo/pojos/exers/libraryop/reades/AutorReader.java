package org.example.poo.pojos.exers.libraryop.reades;

import org.example.poo.pojos.exers.libraryop.model.Author;

import java.util.Scanner;

public class AutorReader {
    private final Scanner scanner;

    public AutorReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Author read() {
        System.out.println("Datos del autor");

        System.out.println("Nif");
        String nif = scanner.nextLine();

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Apellido");
        String surname = scanner.nextLine();

        return new Author(
                nif,
                name,
                surname
        );
    }

}
