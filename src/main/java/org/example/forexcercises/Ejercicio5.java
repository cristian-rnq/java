package org.example.forexcercises;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escribe dos años");
        int year = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Otro año");
        int year2= scanner.nextInt();
        scanner.nextLine();

        int fechaAlta;
        int fechaBaja;

        if (year<year2){
            fechaAlta =year;
            fechaBaja=year2;
        }else {
            fechaAlta=year2;
            fechaBaja=year;
        }
            for (int i =year;year<=year2;year++){
                if (year %4==0 && year %100!=0){
                System.out.println(year);
            }
        }
    }
}
