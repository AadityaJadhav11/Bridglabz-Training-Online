// Abundant number check
import java.util.Scanner;

class L3_Q09_AbundantNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate the input
        if (number > 0) {
            // Add all divisors smaller than the number
            long sum = 0;
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum += i;
                }
            }
            System.out.println(sum > number ? "Abundant Number" : "Not an Abundant Number");
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner
        input.close();
    }
}
