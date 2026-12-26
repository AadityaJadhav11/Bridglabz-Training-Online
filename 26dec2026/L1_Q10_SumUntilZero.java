// Add numbers until the user enters 0
import java.util.Scanner;

class L1_Q10_SumUntilZero {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Running total
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();

        // Keep adding until 0 is entered
        while (value != 0) {
            total += value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }
        System.out.println("The total is " + total);

        // Close the Scanner
        input.close();
    }
}
