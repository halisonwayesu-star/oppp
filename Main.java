package com.mybank;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) {
        // Part (c) - Custom Checked Exception
        System.out.println("\n--- Part (c): Custom Checked Exception ---");
        BankAccount account = new BankAccount(100.0);
        System.out.println("Initial Balance: " + account.getBalance());

        try {
            account.withdraw(50.0);
            account.withdraw(70.0); // This should throw InsufficientFundsException
        } catch (InsufficientFundsException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }

        // Part (d) - Try-with-resources
        System.out.println("\n--- Part (d): Try-with-resources ---");
        String testFilePath = "test.txt";

        // Create a dummy file for testing
        try (PrintWriter writer = new PrintWriter(new FileWriter(testFilePath))) {
            writer.println("Line 1 of test file.");
            writer.println("Line 2 of test file.");
        } catch (IOException e) {
            System.err.println("Error creating test file: " + e.getMessage());
        }

        System.out.println("\nProcessing file with legacy method:");
        FileHandler.processFileLegacy(testFilePath);

        System.out.println("\nProcessing file with try-with-resources:");
        FileHandler.processFileWithTryResources(testFilePath);

        // Demonstrate error handling with try-with-resources (e.g., non-existent file)
        System.out.println("\nProcessing non-existent file with try-with-resources:");
        FileHandler.processFileWithTryResources("nonexistent.txt");
    }
}
