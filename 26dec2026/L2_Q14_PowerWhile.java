// Power of a number using while loop
import java.util.Scanner;

class L2_Q14_PowerWhile {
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
            // Multiply until counter reaches power
            long result = 1;
            int counter = 0;
            while (counter != power) {
                result *= number;
                counter++;
            }
            System.out.println(number + " ^ " + power + " = " + result);
        } else {
            System.out.println("Please enter positive integers");
        }

        // Close the Scanner
        input.close();
    }
}
