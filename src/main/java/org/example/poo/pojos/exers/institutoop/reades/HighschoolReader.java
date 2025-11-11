package org.example.poo.pojos.exers.institutoop.reades;

import org.example.poo.pojos.exers.institutoop.model.Highschool;
import org.example.poo.pojos.exers.institutoop.model.Studient;

import java.util.Scanner;

public class HighschoolReader {
    private final Scanner scanner;
    private final StudientReader studientRead;

    public HighschoolReader(Scanner scanner, StudientReader studientRead) {
        this.scanner = scanner;
        this.studientRead = studientRead;
    }

    public Highschool read() {
        System.out.println("Dame los datos del instituto");
        String nameSchool = scanner.nextLine();

        System.out.println("Dime cantidad de los alumnos ");
        int numStudient = scanner.nextInt();
        scanner.nextLine();

        Studient[] studients = new Studient[numStudient];

        for (int i = 0; i < numStudient; i++) {
            studients[i] = studientRead.read();
        }
       return new Highschool(
               nameSchool,
               studients
       );
    }
}
