package com.ugnavigate.utils;

import java.util.Scanner;

public class InputUtils {

    private static final Scanner scanner = new Scanner(System.in);

    public static String getUserInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static int getUserInputAsInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next(); // clear the invalid input
        }
        return scanner.nextInt();
    }

    public static double getUserInputAsDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a decimal number: ");
            scanner.next(); // clear the invalid input
        }
        return scanner.nextDouble();
    }

    public static void closeScanner() {
        scanner.close();
    }
}