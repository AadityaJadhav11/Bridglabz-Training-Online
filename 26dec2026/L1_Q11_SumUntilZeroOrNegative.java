// Add numbers until 0 or a negative number using break
import java.util.Scanner;

class L1_Q11_SumUntilZeroOrNegative {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Running total
        double total = 0.0;

        // Infinite loop, exited with break
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double value = input.nextDouble();
            if (value <= 0) {
                break;
            }
            total += value;
        }
        System.out.println("The total is " + total);

        // Close the Scanner
        input.close();
    }
}
