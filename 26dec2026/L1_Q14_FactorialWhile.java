// Factorial using a while loop
import java.util.Scanner;

class L1_Q14_FactorialWhile {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate the input
        if (number > 0 && number <= 20) {
            // Multiply from 1 to number
            long factorial = 1;
            int counter = 1;
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer from 1 to 20");
        }

        // Close the Scanner
        input.close();
    }
}
