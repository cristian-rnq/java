package org.example.cabeceras;

import java.util.Scanner;

public class Metodos5 {
    public static Scanner scanner = new Scanner(System.in);

    public static int options() {
        int option;

        do {
            printMenu();
            option = scanner.nextInt();
            scanner.nextLine();

        } while (option != 4);

        return option;
    }

    public static void printMenu() {
        System.out.println("1.Sumatorio");
        System.out.println("2.Factorial");
        System.out.println("3.Media");
        System.out.println("Salir");

    }

    public static void main(String[] args) {
        options();
    }

}
