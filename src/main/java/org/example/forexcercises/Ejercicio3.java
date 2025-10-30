package org.example.forexcercises;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dame un entero positivo");
        int number = scanner.nextInt();
        int sum = 0;
        scanner.nextLine();

        for (int i=0 ;i<=number;i++){
            sum = sum + i;
        }
        System.out.println(sum);

    }
}
