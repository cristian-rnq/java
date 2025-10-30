package org.example.whileexcercises;

import java.util.Scanner;

public class Ejer8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Pedir 10 números. Mostrar la media de los números positivos,
        //la media de los números negativos y la cantidad de ceros.

        int cant =0;

        while (cant<10){
            System.out.println("Escribe 10 numeros");
            int number=scanner.nextInt();
            scanner.nextLine();
        }
    }
}
