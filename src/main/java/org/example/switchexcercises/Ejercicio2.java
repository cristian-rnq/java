package org.example.switchexcercises;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Escribe un valor + o -");
        String val = scanner.nextLine();

        switch (val){
            case "+":
                System.out.println("Dame un double a: ");
                double a = scanner.nextDouble();
                scanner.nextLine();

                System.out.println("Dame un double b: ");
                double b = scanner.nextDouble();
                scanner.nextLine();

                double sum = a + b;
                System.out.println("La suma es: " + sum);
                break;
            case "-":
                System.out.println("Dame un int a");
                int numa = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Dame un int b");
                int numb = scanner.nextInt();
                scanner.nextLine();

                int rest = numa-numb;
                System.out.println("La resta es: " + rest);
                break;
            default:
                System.out.println("Operacion invalida");

        }

    }
}
