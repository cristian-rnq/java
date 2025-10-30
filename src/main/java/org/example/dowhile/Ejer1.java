package org.example.dowhile;

import java.util.Scanner;

public class Ejer1 {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        int option;

        do {
            System.out.println("-----ELige una opcion----");
            System.out.println("1. Saluda");
            System.out.println("2. Grita");
            System.out.println("3. Salir");

            option = scanner.nextInt();

            if (option == 1) {
                System.out.println("Escribe tu nombre: ");
                String name = scanner.nextLine();
                System.out.println("Hola " + name);

            } else if (option == 2) {
                System.out.println("Escribe tu nombre: ");
                String name = scanner.nextLine();
                scanner.nextLine();
                System.out.println("Cuidado " + name + "!");
            } else {
                System.out.println("Salir");
            }

        } while (option != 3);
        System.out.println("Error");
    }
}
