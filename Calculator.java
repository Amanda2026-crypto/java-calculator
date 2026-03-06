/**
 * Simple Calculator Application
 * Software Engineering Assignment - March 2026
 * 
 * A basic calculator that performs arithmetic operations
 * Written in Java (Statically Typed Language)
 */

import java.util.Scanner;

public class Calculator {
    
    // Addition method
    public static double add(double a, double b) {
        return a + b;
    }
    
    // Subtraction method
    public static double subtract(double a, double b) {
        return a - b;
    }
    
    // Multiplication method
    public static double multiply(double a, double b) {
        return a * b;
    }
    
    // Division method with error checking
    public static String divide(double a, double b) {
        if (b == 0) {
            return "Error: Cannot divide by zero";
        }
        return String.valueOf(a / b);
    }
    
    // Display menu and get user choice
    public static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           SIMPLE CALCULATOR IN JAVA");
        System.out.println("           Running on: " + java.time.LocalDateTime.now());
        System.out.println("=".repeat(50));
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");
        System.out.print("Enter your choice (1-5): ");
    }
    
    // Main program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            displayMenu();
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                if (choice == 5) {
                    System.out.println("\nThank you for using Java Calculator!");
                    System.out.println("Goodbye!");
                    System.out.println("=".repeat(50));
                    running = false;
                    continue;
                }
                
                if (choice >= 1 && choice <= 4) {
                    // Get numbers from user
                    System.out.print("Enter first number: ");
                    double num1 = Double.parseDouble(scanner.nextLine());
                    
                    System.out.print("Enter second number: ");
                    double num2 = Double.parseDouble(scanner.nextLine());
                    
                    // Perform calculation based on choice
                    switch(choice) {
                        case 1:
                            System.out.printf("Result: %.2f + %.2f = %.2f%n", 
                                            num1, num2, add(num1, num2));
                            break;
                        case 2:
                            System.out.printf("Result: %.2f - %.2f = %.2f%n", 
                                            num1, num2, subtract(num1, num2));
                            break;
                        case 3:
                            System.out.printf("Result: %.2f * %.2f = %.2f%n", 
                                            num1, num2, multiply(num1, num2));
                            break;
                        case 4:
                            String result = divide(num1, num2);
                            System.out.printf("Result: %.2f / %.2f = %s%n", 
                                            num1, num2, result);
                            break;
                    }
                } else {
                    System.out.println("Invalid choice. Please enter 1-5.");
                }
                
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid numbers.");
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
        
        scanner.close();
    }
}