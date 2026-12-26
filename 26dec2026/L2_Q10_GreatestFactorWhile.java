// Greatest factor besides itself using while loop
import java.util.Scanner;

class L2_Q10_GreatestFactorWhile {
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
            int counter = number - 1;
            while (counter > 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }
            System.out.println("Greatest factor of " + number + " is " + greatestFactor);
        } else {
            System.out.println("Please enter an integer greater than 1");
        }

        // Close the Scanner
        input.close();
    }
}
