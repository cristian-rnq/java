package org.example.whileexcercises;

import java.util.Scanner;

public class Ejer2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe un numero double");
        double number = scanner.nextDouble();

        System.out.println("Escribe un segundo double");
        double number2 = scanner.nextDouble();

        while (number <= number2) {
            System.out.println("Repite el segundo numero");
            number2 = scanner.nextDouble();
        }
        System.out.println("los numeros son: " + number + " y " + number2);
    }
}
