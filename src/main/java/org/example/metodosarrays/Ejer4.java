package org.example.metodosarrays;

import java.util.Scanner;


public class Ejer4 {

    public static Scanner scanner = new Scanner(System.in);

    public static int askSize() {
        int num;
        do {

            System.out.println("Dame el tamaño para tu array ");
            num = scanner.nextInt();
            scanner.nextLine();

        } while (num < 0);

        return num;
    }

    public static int[] askNumbers() {

        int num = askSize();
        int[] numbers = new int[num];

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Numero para tu array");
            numbers[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return numbers;
        //estos metodos se repiten en todos los arrays
    }

    public static int[] reverse(int[] numbers) {

        int[] reversed = new int[numbers.length];
        for (int i =0; i<numbers.length;i++){

        }
        return reversed;
    }
}
