package org.example.whileexcercises;

import java.util.Random;
import java.util.Scanner;

public class Ejer5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random r = new Random();
        int n = r.nextInt(10);

        System.out.println("Adivina el numero del 0 al 10:");
        int number = scanner.nextInt();
        scanner.nextLine();

        while (number != n) {
            if (number > n) {
                System.out.println("El numero es menor que " + number);

            } else {
                System.out.println("El numero es mayor que " + number);
            }
            number = scanner.nextInt();
            scanner.nextLine();
            if (number == n) {
                System.out.println("Acertaste el numero es :" + n);
            }
        }
    }
}
