package org.example.cabeceras;

import java.util.Scanner;

public class Metodos1 {

    public static int sum(int n1, int n2) {
        return n1 + n2;

    }

    public static void printText(int sum) {
        System.out.println("El resultado es: " + sum);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribre dos numeros");
        int number = scanner.nextInt();
        System.out.println("Otro numero");
        int number2 = scanner.nextInt();
        scanner.nextLine();

        printText(sum(number2, number));

    }


}
