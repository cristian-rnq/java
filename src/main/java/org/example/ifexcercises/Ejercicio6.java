package org.example.ifexcercises;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        //calculadora

        System.out.println("Escribe el valor + o - : ");

        String operation = scanner.nextLine();
        if (operation.equals("+")){
            System.out.println("Dame un double a: ");
            double a = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("Dame un double b: ");
            double b = scanner.nextDouble();
            scanner.nextLine();

            double sum = a + b;
            System.out.println("La suma es: " + sum);

        } else if (operation.equals("-")) {
            System.out.println("Dame un int a");
            int a = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Dame un int b");
            int b = scanner.nextInt();
            scanner.nextLine();

            int rest = a-b;
            System.out.println("La resta es: " + rest);

        } else {
            System.out.println("Si no es ninguno de los dos operacion no valida");
        }

    }
}
