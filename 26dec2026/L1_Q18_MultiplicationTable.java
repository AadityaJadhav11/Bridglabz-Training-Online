// Multiplication table from 6 to 9
import java.util.Scanner;

class L1_Q18_MultiplicationTable {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Table range
        int start = 6;
        int end = 9;
        for (int i = start; i <= end; i++) {
            int product = number * i;
            System.out.println(number + " * " + i + " = " + product);
        }

        // Close the Scanner
        input.close();
    }
}
