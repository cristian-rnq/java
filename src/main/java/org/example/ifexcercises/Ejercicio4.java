package org.example.ifexcercises;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe un 8 caracteres");
        String string = scanner.nextLine();

        if (string.length()<8){
            System.out.println("Demasiado pequeño");
        } else if (string.length()>8) {
            System.out.println("Demasiado grande");
        } else {
            System.out.println("Es valido");
        }


    }
}
