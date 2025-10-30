package org.example.forexcercises;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escibre dos numeros");
        int numa = scanner.nextInt();
        scanner.nextLine();
        int numb = scanner.nextInt();
        scanner.nextLine();

        if (numa <= numb){
            for (int i = numa; numa<numb;numa++){
                System.out.println(numa);
            }
        } if (numb <= numa) {
            for (int i = numb;numb<=numa;numb++){
                System.out.println(numb);
            }
        }
    }
}
