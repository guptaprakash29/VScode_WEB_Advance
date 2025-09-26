package com.golu.OOP.Sep24;

import java.util.Scanner;

public class FibonacciSeriesUsingRecursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        System.out.print("Fibonacci Series: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        sc.close();
    }

    // Recursive function
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;   // base case
        } else if (n == 1) {
            return 1;   // base case
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2); // recursion
        }
    }
}
