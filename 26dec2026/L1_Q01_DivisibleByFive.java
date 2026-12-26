// Check if a number is divisible by 5
import java.util.Scanner;

class L1_Q01_DivisibleByFive {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Divisor and result
        int divisor = 5;
        String result = (number % divisor == 0) ? "Yes" : "No";
        System.out.println("Is the number " + number + " divisible by " + divisor + "? " + result);

        // Close the Scanner
        input.close();
    }
}
