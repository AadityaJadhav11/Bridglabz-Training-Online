// Check whether a person can vote
import java.util.Scanner;

class L1_Q05_VotingEligibility {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read age from the user
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Minimum voting age
        int votingAge = 18;
        if (age >= votingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        // Close the Scanner
        input.close();
    }
}
