package com.mybank;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileHandler {

    public static void processFileLegacy(String filePath) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Legacy Read: " + line);
            }
        } catch (IOException e) {
            System.err.println("Legacy Error reading file: " + e.getMessage());
        } finally {
            if (br != null) {
                try {
                    br.close();
                    System.out.println("Legacy: BufferedReader closed.");
                } catch (IOException e) {
                    System.err.println("Legacy Error closing BufferedReader: " + e.getMessage());
                }
            }
        }
    }

    public static void processFileWithTryResources(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Try-with-resources Read: " + line);
            }
        } catch (IOException e) {
            System.err.println("Try-with-resources Error reading file: " + e.getMessage());
        }
        System.out.println("Try-with-resources: BufferedReader implicitly closed.");
    }
}
