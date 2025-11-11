package org.example.poo.pojos.exers.institutoop.reades;

import org.example.poo.pojos.exers.institutoop.model.Studient;

import java.util.Scanner;

public class StudientReader {
    private final Scanner scanner;

    public StudientReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Studient read() {

        System.out.println("Datos del estudiante");

        System.out.println("Escribe nombre del estudiante ");
        String nameStudient = scanner.nextLine();

        System.out.println("Apellido del estudiante");
        String surmane = scanner.nextLine();

        System.out.println("localizacion del estudiante");
        String location = scanner.nextLine();

        return new Studient(nameStudient, surmane, location);
    }

}
