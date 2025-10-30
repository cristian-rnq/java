package org.example.arrays;

public class Ejer3 {
    public static void main(String[] args) {
        int[] numbers = {4, 8, 9, 1};

        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {

            int num = numbers[i];
            sum = sum + num;

        }
        System.out.println(sum);
    }
}
