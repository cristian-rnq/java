package org.example.forexcercises;

import javax.security.sasl.SaslClient;
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cuantos numeros introducir: ");
        int nums = scanner.nextInt();
        scanner.nextLine();

        int negativos=0;

        if (nums>=0){
           for(int i=1;i<=nums;i++){
               System.out.println("Introduce numero "+i+" :");
               int nums2 =scanner.nextInt();
               scanner.nextLine();
               if (nums2<0){
                   negativos++;
               }
           }
            System.out.println("Cantidad de negativos: " + negativos);
        }else {
            System.out.println("Error");
        }
    }
}
