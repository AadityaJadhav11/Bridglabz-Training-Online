// Print odd and even numbers from 1 to n
import java.util.Scanner;

class L1_Q16_OddEvenNumbers {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate the input
        if (number > 0) {
            // Check every number from 1 to number
            for (int i = 1; i <= number; i++) {
                    String type = (i % 2 == 0) ? "an even" : "an odd";
                System.out.println(i + " is " + type + " number");
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner
        input.close();
    }
}
