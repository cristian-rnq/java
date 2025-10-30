package org.example.arrays;

import java.util.Scanner;

public class Ejer4 {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Cuantos nombres quiere introducir");
        int num = scanner.nextInt();
        scanner.nextLine();

        String[] names = new String[num];

        for (int i = 0; i < names.length; i++) {
            System.out.println("Dame el nombre");
            String name = scanner.nextLine();
            names[i] = name;
        }
        for (String n : names) {
            System.out.println("Nombre: " + n);
        }
    }
}
