package org.example.metodosarrays;

public class Ejer1 {

    public static int max(int[] numbers) {
        int max = numbers[0];
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        return max;
    }

    public static void printMax(int max) {
        System.out.println("El maximo es: " + max);
    }

    public static void main(String[] args) {

        int[] numbers = {1, 3, 5, 0};
        int max = max(numbers);
        printMax(max);
    }

}
