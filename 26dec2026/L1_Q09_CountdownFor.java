// Rocket launch countdown using a for loop
import java.util.Scanner;

class L1_Q09_CountdownFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read start from the user
        System.out.print("Enter countdown start: ");
        int start = input.nextInt();

        // Count down until 1
        for (int counter = start; counter >= 1; counter--) {
            System.out.println(counter);
        }

        // Close the Scanner
        input.close();
    }
}
