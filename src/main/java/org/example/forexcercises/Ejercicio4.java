package org.example.forexcercises;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe un entero positivo");
        int number = scanner.nextInt();
        scanner.nextLine();
        int multi =1;

        for (int i = 1; i <=number; i++) {
            multi = multi * i;
        }
        System.out.println(multi);
    }
}