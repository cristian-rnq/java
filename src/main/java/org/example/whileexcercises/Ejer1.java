package org.example.whileexcercises;

import java.util.Scanner;

public class Ejer1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduzca dos enteros: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Introduzca numero 2: ");
        int number2 = scanner.nextInt();

        while (number2 <= number) {
            System.out.println("Introduzca otra vez  numero 2: ");
            number2 = scanner.nextInt();
            scanner.nextLine();
        }
        System.out.println("los numeros son: " + number + " y " + number2);
    }
}
