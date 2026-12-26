// Power of a number using for loop
import java.util.Scanner;

class L2_Q12_PowerFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        // Read power from the user
        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Validate the input
        if (number > 0 && power > 0) {
            // Multiply the result by number, power times
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(number + " ^ " + power + " = " + result);
        } else {
            System.out.println("Please enter positive integers");
        }

        // Close the Scanner
        input.close();
    }
}
