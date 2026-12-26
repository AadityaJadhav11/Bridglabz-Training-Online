// Multiples of a number below 100 using for loop
import java.util.Scanner;

class L2_Q11_MultiplesFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate the input
        if (number > 0 && number < 100) {
            // Run backwards through all values below 100
            int limit = 100;
            for (int i = limit - 1; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        } else {
            System.out.println("Please enter a positive integer below 100");
        }

        // Close the Scanner
        input.close();
    }
}
