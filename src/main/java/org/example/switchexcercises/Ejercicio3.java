package org.example.switchexcercises;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ejemplo de 8 caracteres");
        String word = scanner.nextLine();

        switch (word.length()){
            case 8:
                System.out.println("Es valido");
                break;
            default:
                System.out.println("Es inválido");
        }
    }
}
