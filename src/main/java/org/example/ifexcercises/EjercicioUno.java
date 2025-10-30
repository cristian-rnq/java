package org.example.ifexcercises;

import java.util.Scanner;

public class EjercicioUno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dame dos numeros enteros: ");
        int number1 = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Otro numero");
        int number2 = scanner.nextInt();
        scanner.nextLine();

        if (number1 > number2){
            System.out.println("Numero " +number1+ " es mayor");
        } else if (number1 == number2) {
            System.out.println("Numero 1 y Numero 2 son iguales");
        }else {
            System.out.println("Numero " +number2+ " es mayor");
        }

    }
}
