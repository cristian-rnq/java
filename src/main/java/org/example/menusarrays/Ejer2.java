package org.example.menusarrays;

import java.util.Scanner;

public class Ejer2 {
    public static Scanner scanner = new Scanner(System.in);

    public static int askNumbers() {
        int num;
        do {
            System.out.println("Di el tamaño del array");
            num = scanner.nextInt();
            scanner.nextLine();
        } while (num < 0);

        return num;
    }

    public static int[] aksNumbers() {
        int num = askNumbers();
        int[] numbers = new int[num];

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Pon un numero");
            numbers[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return numbers;
    }
    public static int sum(int[] aksNumbers){
        int sum = 0;
        int[] numbers = aksNumbers();
        for (int number : numbers){
            sum = sum + number;
        }
        return sum;
    }

    public static void main(String[] args) {
        aksNumbers();
    }
}
