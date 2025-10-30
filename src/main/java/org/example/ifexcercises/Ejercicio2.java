package org.example.ifexcercises;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dame un entero: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        if (number == 0){
            System.out.println("Es Cero");
        } else if (number % 2==1) {
            System.out.println("Es impar");
        } else if (number % 2==0) {
            System.out.println("Es par");
        }

    }
}
