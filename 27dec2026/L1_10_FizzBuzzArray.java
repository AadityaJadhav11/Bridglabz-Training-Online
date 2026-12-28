import java.util.Scanner;

/**
 * Level 1 - Program 10: FizzBuzzArray
 * Complete solution following the lab PDF instructions.
 */
class L1_10_FizzBuzzArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate the upper limit.
        if (number <= 0) {
            System.out.println("Invalid number. Enter a positive integer.");
            input.close();
            return;
        }

        String[] results = new String[number + 1];

        // Store FizzBuzz values from zero through the entered number, as specified.
        for (int value = 0; value < results.length; value++) {
            if (value % 3 == 0 && value % 5 == 0) {
                results[value] = "FizzBuzz";
            } else if (value % 3 == 0) {
                results[value] = "Fizz";
            } else if (value % 5 == 0) {
                results[value] = "Buzz";
            } else {
                results[value] = String.valueOf(value);
            }
        }

        // Display each result with a one-based position number.
        for (int index = 0; index < results.length; index++) {
            System.out.println("Position " + (index + 1) + " = " + results[index]);
        }
        input.close();
    }
}
