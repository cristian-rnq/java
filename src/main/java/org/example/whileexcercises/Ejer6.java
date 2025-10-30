package org.example.whileexcercises;

import java.util.Scanner;

public class Ejer6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int num = 0;
        System.out.println("Cantidad a Introducir: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        while (number <= 1) {
            System.out.println("Numero tiene que ser mayor: ");
            number = scanner.nextInt();
            scanner.nextLine();

        }
            for (int i = 0; i < number; i++) {
                System.out.println("Introducir numero: ");
                number = scanner.nextInt();
                scanner.nextLine();
                sum = sum + number;
            }
    }
}
