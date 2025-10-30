package org.example.forexcercises;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe un entero");
        int number = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Escribe un mensaje");
        String words = scanner.nextLine();

        for (int i = 0 ;i<number ;i++){
            System.out.println(words);
        }
    }
}
