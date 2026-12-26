// Count the digits in an integer
import java.util.Scanner;

class L3_Q06_CountDigits {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Digit counter and working copy
        int count = 0;
        int remaining = number;

        // do-while so that 0 is counted as one digit
        do {
            remaining = remaining / 10;
            count++;
        } while (remaining != 0);

        System.out.println("Number of digits in " + number + " is " + count);

        // Close the Scanner
        input.close();
    }
}
