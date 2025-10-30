package org.example.cabeceras;

import java.util.Scanner;

public class Metodos3 {
    public static Scanner scanner = new Scanner(System.in);

    public static int menu() {
        int option;
        do {
            option = askOption();

            if (option == 1) {
                saluda();
            } else if (option == 2) {
                grita();
            }else {
                salir();
            }

        } while (option != 3);
        return option;
    }

    public static String askName(Scanner scanner) {
        System.out.println("Escribe tu nombre");
        return scanner.nextLine();
    }

    public static void saluda() {
        String name = askName(scanner);
        System.out.println("Hola , " + name);
    }

    public static void grita() {
        String name = askName(scanner);
        System.out.println("Cuidado " + name);
    }

    public static void salir() {
        System.out.println("adios");
    }

    public static void main(String[] args) {
        menu();
    }
    public static int askOption(){
        System.out.println("1. Saluda");
        System.out.println("2. Grita ");
        System.out.println("3. Salir ");


        int option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }
}
