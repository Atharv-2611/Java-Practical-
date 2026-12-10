import java.util.InputMismatchException;
import java.util.Scanner;

public class Exp01_Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String decide;

        do {
            System.out.println("\n*** Arithmetic Calculator Menu ***");

            try {
                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();

                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();

                System.out.print("Enter operation (+, -, *, /, %): ");
                String operator = scanner.next();

                double result;

                switch (operator) {
                    case "+":
                        result = num1 + num2;
                        System.out.println("Sum: " + result);
                        break;

                    case "-":
                        result = num1 - num2;
                        System.out.println("Subtraction: " + result);
                        break;

                    case "*":
                        result = num1 * num2;
                        System.out.println("Multiplication: " + result);
                        break;

                    case "/":
                        if (num2 == 0) {
                            System.out.println("Division by zero is not allowed!");
                        } else {
                            result = num1 / num2;
                            System.out.println("Division: " + result);
                        }
                        break;

                    case "%":
                        if (num2 == 0) {
                            System.out.println("Modulus by zero is not allowed!");
                        } else {
                            result = num1 % num2;
                            System.out.println("Modulus: " + result);
                        }
                        break;

                    default:
                        System.out.println("Enter a valid operator (+, -, *, /, %)!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numeric values.");
                scanner.nextLine();
            }

            System.out.print("Do you want to calculate again? (y/Y for yes, any other key to exit): ");
            decide = scanner.next();

        } while (decide.equalsIgnoreCase("y"));

        System.out.println("Thanks for using the calculator!");
        scanner.close();
    }
}
