package org.example.cabeceras;

import java.util.Scanner;

public class Metodos2 {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int n1 = askInt();
        int n2 = askInt();

        int operation = mult(n1, n2);
        printText(operation);

    }

    public static int mult(int n1, int n2) {
        return n1 * n2;
    }

    public static void printText(int mult) {
        System.out.println("El resultado es: " + mult);
    }
    public static int askInt(){
        System.out.println("Dame dos numeros");
        int n1 = scanner.nextInt();
        return n1;
    }
}

