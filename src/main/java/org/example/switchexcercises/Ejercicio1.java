package org.example.switchexcercises;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Dame un valor int :");
        int number = scanner.nextInt();
        scanner.nextLine();

        switch (number){
            case 0,1,2,3,4,5,21,22,23:
                System.out.println("Buenas noches");
                break;
            case 6,7,8,9,10,11,12:
                System.out.println("Buenos dias");
                break;
            case 13,14,15,16,17,18,19,20:
                System.out.println("Buenas tardes");
                break;
            default:
                System.out.println("Hora inválida");
        }

    }
}
