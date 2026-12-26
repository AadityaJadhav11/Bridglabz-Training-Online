// Check which of 3 numbers is the largest
import java.util.Scanner;

class L1_Q03_LargestCheck {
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

        // Compare each number with the other two
        boolean isFirstLargest = number1 >= number2 && number1 >= number3;
        boolean isSecondLargest = number2 >= number1 && number2 >= number3;
        boolean isThirdLargest = number3 >= number1 && number3 >= number2;

        // Print the results
        System.out.println("Is the first number the largest? " + (isFirstLargest ? "Yes" : "No"));
        System.out.println("Is the second number the largest? " + (isSecondLargest ? "Yes" : "No"));
        System.out.println("Is the third number the largest? " + (isThirdLargest ? "Yes" : "No"));

        // Close the Scanner
        input.close();
    }
}
