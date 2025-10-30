package org.example.ifexcercises;

import java.util.Scanner;

public class IfExample {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Escribe un numero");
        int number = scanner.nextInt();
        scanner.nextLine();

        System.out.println("otro numero ");
        int number2 = scanner.nextInt();
        scanner.nextLine();

        if(number < number2){
            System.out.println("numero 1 es mayor");
        }else if(number2 < number){
            System.out.println("number 2 es mayor");
        }else{
            System.out.println("ninguno es mayor");
        }
    }
}
