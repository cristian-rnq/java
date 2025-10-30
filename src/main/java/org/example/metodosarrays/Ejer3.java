package org.example.metodosarrays;

import java.util.Scanner;

public class Ejer3 {
    public static Scanner scanner = new Scanner(System.in);

    //numero positivo
    public static int askNumber() {
        int num;
        do {
            num = scanner.nextInt();
            scanner.nextLine();

        } while (num < 0);

        return num;
    }

    //tamaño del array
    public static int[] askSize() {

        System.out.println("Dame el tamaño para tu array ");
        int num = askNumber();

        int[] numbers = new int[num];

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Numero para tu array");
            numbers[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return numbers;
    }
//calcaulo de la media
    public static double media(int[] numbers) {

        double sum = 0;
        for (int number : numbers) {
            sum = sum + number;
        }
        double media = sum / numbers.length;
        return media;
    }

    public static void main(String[] args) {
        int[] numbers = askSize();
        System.out.println(media(numbers));
    }
}
