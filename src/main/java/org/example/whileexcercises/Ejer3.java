package org.example.whileexcercises;

import java.util.Scanner;

public class Ejer3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe un numero: ");
        int number = scanner.nextInt();
        scanner.nextLine();


        System.out.println("¿Quieres seguir?");
        String leter = scanner.nextLine();

        while (leter.equals("S") || leter.equals("s")) {
            System.out.println("Introduce numero");
            number = scanner.nextInt();
            scanner.nextLine();

            System.out.println("¿Quieres seguir?");
            leter = scanner.nextLine();

            if (leter.equals("n") || leter.equals("N")) {
                System.out.println("FIN");
            }

        }
    }
}
