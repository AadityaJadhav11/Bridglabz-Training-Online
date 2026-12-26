// Rocket launch countdown using a while loop
import java.util.Scanner;

class L1_Q08_CountdownWhile {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read counter from the user
        System.out.print("Enter countdown start: ");
        int counter = input.nextInt();

        // Count down until 1
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Close the Scanner
        input.close();
    }
}
