// Greatest factor besides itself using for loop
import java.util.Scanner;

class L2_Q09_GreatestFactorFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate the input
        if (number > 1) {
            // Search downwards and stop at the first factor
            int greatestFactor = 1;
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("Greatest factor of " + number + " is " + greatestFactor);
        } else {
            System.out.println("Please enter an integer greater than 1");
        }

        // Close the Scanner
        input.close();
    }
}
