// Harshad number check
import java.util.Scanner;

class L3_Q08_HarshadNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate the input
        if (number > 0) {
            // Add up the digits
            int sum = 0;
            int remaining = number;
            while (remaining != 0) {
                sum += remaining % 10;
                remaining = remaining / 10;
            }

            // Check divisibility by the digit sum
            System.out.println(number % sum == 0 ? "Harshad Number" : "Not a Harshad Number");
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner
        input.close();
    }
}
