package org.example.whileexcercises;

import java.util.Scanner;

public class Ejer4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int cont = 0;
        int number = 0;

        while (number >= 0) {

            System.out.println("Introduzca numeros: ");
            number = scanner.nextInt();
            scanner.nextLine();

            if (number < 0) {
                System.out.println("La suma de positivos son:" + cont);
            }
            cont++;
        }


    }
}
