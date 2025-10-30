package org.example.forexcercises;

import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //pedir que introduzca los datos
        System.out.print("Cantidad de numeros a introducir:");
        int nums = scanner.nextInt();
        scanner.nextLine();

        int max=0;
        int min=0;
        //numeros a introducir
        if(nums>0){
            for (int i = 1;i<=nums;i++){
                System.out.println("Escribe numero "+ i +":");
                int nums2= scanner.nextInt();
                scanner.nextLine();

                max=nums2;

                if (nums2<max){
                    System.out.println(max);
                }

            }
        }else {
            System.out.println("Error");
        }
    }
}
