package org.example.cabeceras;

import java.util.Scanner;

public class Metodos4 {
    public static Scanner scanner = new Scanner(System.in);

    public static int menu() {
        int option;

        do {
            option = option();
            if (option == 1) {
                sum();
            } else if (option == 2) {
                rest();
            } else if (option == 3) {
                mult();
            }
        } while (option != 3);
        return option;
    }

    public static int askNumber() {
        System.out.println("Escribir dos numeros");
        int n1 = scanner.nextInt();
        scanner.nextLine();
        return n1;
    }

    public static void sum() {
        int n1 = askNumber();
        int n2 = askNumber();
        int operation = n1 + n2;
        System.out.println(operation);
    }

    public static void rest() {
        int n1 = askNumber();
        int n2 = askNumber();
        int operation = n1 - n2;
        System.out.println(operation);
    }

    public static void mult() {
        int n1 = askNumber();
        int n2 = askNumber();
        int operation = n1 * n2;
        System.out.println(operation);
    }

    public static int option() {
        System.out.println("1. Sumar");
        System.out.println("2. restar");
        System.out.println("3. multiplicar");

        int option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

    public static void main(String[] args) {

        menu();

    }

}
