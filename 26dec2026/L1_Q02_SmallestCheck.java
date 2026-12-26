// Check if the first of 3 numbers is the smallest
import java.util.Scanner;

class L1_Q02_SmallestCheck {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number1 from the user
        System.out.print("Enter number1: ");
        int number1 = input.nextInt();
        // Read number2 from the user
        System.out.print("Enter number2: ");
        int number2 = input.nextInt();
        // Read number3 from the user
        System.out.print("Enter number3: ");
        int number3 = input.nextInt();

        // Compare the first number with the other two
        boolean isFirstSmallest = number1 <= number2 && number1 <= number3;
        System.out.println("Is the first number the smallest? " + (isFirstSmallest ? "Yes" : "No"));

        // Close the Scanner
        input.close();
    }
}
