// Check whether a number is prime
import java.util.Scanner;

class L3_Q04_PrimeNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Only numbers greater than 1 can be prime
        boolean isPrime = number > 1;

        // Look for any divisor other than 1 and the number
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(number + (isPrime ? " is a Prime Number" : " is not a Prime Number"));

        // Close the Scanner
        input.close();
    }
}
