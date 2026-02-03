package com.yurii.pavlenko;

import java.util.Locale;
import java.util.Scanner;

/**
 * VendingMachine: Processes customer payments using interactive input.
 * Demonstrates the use of Scanner class for reading double values from the console.
 */
public class VendingMachine {
    public static void main(String[] args) {
        // Creating a Scanner object to read input from the standard input stream
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        // Asking the customer to enter the payment
        System.out.print("Please enter the payment amount: ");

        // Reading the double value from the customer
        double customerPayment = scanner.nextDouble();

        // Confirming the received amount to the user
        System.out.println("Amount deposited: " + customerPayment);

        // Closing the scanner to prevent resource leaks
        scanner.close();
    }
}