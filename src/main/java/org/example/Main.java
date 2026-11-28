
package org.example;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public static boolean isPalindrome(int number) {
        long original = Math.abs((long) number);
        long reversed = 0;
        long temp = original;

        while (temp > 0) {
            reversed = reversed * 10 + temp % 10;
            temp /= 10;
        }

        return original == reversed;
    }

    public static boolean isPerfectNumber(int number) {
        if (number < 1) {
            return false;
        }

        int sum = 0;

        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        return sum == number;
    }

    public static String numberToWords(int number) {
        if (number < 0) {
            return "Invalid Value";
        }

        if (number == 0) {
            return "Zero";
        }

        String[] words = {
                "Zero", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine"
        };

        String result = "";
        int divisor = 1;

        while (number / divisor >= 10) {
            divisor *= 10;
        }

        while (divisor > 0) {
            int digit = number / divisor;
            result += words[digit] + " ";
            number %= divisor;
            divisor /= 10;
        }

        return result.trim();
    }
}
