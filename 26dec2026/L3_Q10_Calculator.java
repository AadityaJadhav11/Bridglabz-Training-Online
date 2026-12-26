// Calculator using switch...case
import java.util.Scanner;

class L3_Q10_Calculator {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read first from the user
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        // Read second from the user
        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        // Read the operator
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Perform the chosen operation
        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;
            case "-":
                System.out.println("Result: " + (first - second));
                break;
            case "*":
                System.out.println("Result: " + (first * second));
                break;
            case "/":
                if (second == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println("Result: " + (first / second));
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }

        // Close the Scanner
        input.close();
    }
}
