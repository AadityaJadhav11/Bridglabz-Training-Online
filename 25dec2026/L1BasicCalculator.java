// Program 11: Perform addition, subtraction, multiplication and division
import java.util.Scanner;

public class L1BasicCalculator {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Read two floating-point numbers.
        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();

        // Perform the arithmetic operations.
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;

        // Display the results.
        System.out.println("Addition: " + addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);

        // Check the divisor before performing division.
        if (number2 != 0.0) {
            double division = number1 / number2;
            System.out.println("Division: " + division);
        } else {
            System.out.println("Division is not possible because the second number is zero.");
        }

        input.close();
    }
}
