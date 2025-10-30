package org.example.ifexcercises;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe un numero");
        int number = scanner.nextInt();
        scanner.nextLine();

        if (number == 0){
            System.out.println("No es positivo ni negativo");
        } else if (number > 0) {
            System.out.println("Es positivo");
        } else if (number < 0) {
            System.out.println("Es negativo");
        }


    }
}
