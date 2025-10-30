package org.example.ifexcercises;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Numero a");
        int numa = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Numero b");
        int numb = scanner.nextInt();
        scanner.nextLine();

        if (numa > numb){
            int suma = numa + numb;
            System.out.println("Resultado de suma: "+ suma);
        } else if (numa < numb) {
            int resta = numa - numb;
            System.out.println("Resultado de la resta " + resta);
        } else  {
            System.out.println("Dame un numero c ");
            int c = scanner.nextInt();
            scanner.nextLine();

            int suma = numa + numb;

            if (c>suma){
                System.out.println("C es mayor que a y b");
            } else if (c<suma) {
                System.out.println("C es menor que a y b");
            } else  {
                System.out.println("C es igual que a y b");
            }
        }
    }
}
