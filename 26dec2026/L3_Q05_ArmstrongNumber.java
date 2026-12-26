// Armstrong number check (sum of cubes of digits)
import java.util.Scanner;

class L3_Q05_ArmstrongNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Sum of cubes and a working copy of the number
        int sum = 0;
        int originalNumber = number;

        // Process each digit
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum += digit * digit * digit;
            originalNumber = originalNumber / 10;
        }

        // Compare the sum with the number
        if (number >= 0 && sum == number) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }

        // Close the Scanner
        input.close();
    }
}
