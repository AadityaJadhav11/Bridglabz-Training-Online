// Compare for loop sum with the formula
import java.util.Scanner;

class L1_Q13_SumCompareFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate the input
        if (number > 0) {
            // Compute using the formula
            long formulaSum = (long) number * (number + 1) / 2;

            // Compute using a for loop
            long loopSum = 0;
            for (int counter = 1; counter <= number; counter++) {
                loopSum += counter;
            }

            // Compare both results
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using loop: " + loopSum);
            if (formulaSum == loopSum) {
                System.out.println("Both computations are correct");
            } else {
                System.out.println("The results do not match");
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner
        input.close();
    }
}
