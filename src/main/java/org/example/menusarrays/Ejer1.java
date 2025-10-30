package org.example.menusarrays;

import java.util.Scanner;

public class Ejer1 {
    public static Scanner scanner = new Scanner(System.in);

    public static int aksNumber() {
        int num;
        do {
            num = scanner.nextInt();
            scanner.nextLine();

        } while (num < 0);

        return num;
    }

    public static int[] askNumbers() {

        System.out.println("Dame el tamaño para tu array");
        int num = aksNumber();

        int[] numbers = new int[num];

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numero para el array");
            numbers[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return numbers;
    }

    public static int max(int[] numbers) {
        int max = numbers[0];
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        return max;
    }

    public static int min(int[] numbers) {
        int min = numbers[0];
        for (int number : numbers) {
            if (number < min) {
                min = number;
            }
        }
        return min;
    }

    public static double media(int[] numbers) {
        double sum = 0;
        for (int number : numbers) {
            sum = sum + number;
        }
        double media = sum / numbers.length;
        return media;
    }

    public static void optionMax() {
        int[] numbers = askNumbers();
        int max = max(numbers);
        System.out.println("el maximo es: " + max);
    }

    public static void optionMin() {
        int[] numbers = askNumbers();
        int min = min(numbers);
        System.out.println("el minimo es: " + min);
    }

    public static void optionMedia() {
        int[] numbers = askNumbers();
        double media = media(numbers);
        System.out.println("La media es: " + media);
    }

    public static int menu() {

        int option;
        do {

            option = chooseOption();

            if (option == 1) {
                optionMax();
            }
            else if (option == 2) {
                optionMin();
            }
            else if (option == 3) {
                optionMedia();
            }else if (option == 4) {
                System.out.println("Salio...");
            }else {
                System.out.println("opcion invalida");
            }

        } while (option != 4);
        return option;
    }

    private static int chooseOption() {
        int option;
        System.out.println("1.Maximo de array");
        System.out.println("2. minimo de array");
        System.out.println("3. media del array");
        System.out.println("4. salir");

        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

    public static void main(String[] args) {
        menu();
    }
}

//tengo que repasar en invocar los metodos