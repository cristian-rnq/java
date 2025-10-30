package org.example.metodosarrays;

public class Ejer2 {

    public static int sumArray(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum = sum + number;
        }
        return sum;
    }

    public static void printSum(int sum) {
        System.out.println("La suma es: " + sum);
    }

    public static void main(String[] args) {
        int[] numbers = {5, 2, 3, 2};
        int suma = sumArray(numbers);
        printSum(suma);
    }
}
