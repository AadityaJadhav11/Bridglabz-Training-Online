import java.util.Scanner;

/**
 * Level 1 - Program 7: OddAndEvenArrays
 * Complete solution following the lab PDF instructions.
 */
class L1_07_OddAndEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate the input.
        if (number <= 0) {
            System.out.println("Invalid number. Please enter a natural number greater than zero.");
            input.close();
            return;
        }

        int arraySize = number / 2 + 1;
        int[] oddNumbers = new int[arraySize];
        int[] evenNumbers = new int[arraySize];
        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers from 1 through the entered number.
        for (int value = 1; value <= number; value++) {
            if (value % 2 == 0) {
                evenNumbers[evenIndex] = value;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = value;
                oddIndex++;
            }
        }

        // Display the odd and even arrays using their valid element counts.
        System.out.print("Odd numbers: ");
        for (int index = 0; index < oddIndex; index++) {
            System.out.print(oddNumbers[index] + " ");
        }
        System.out.println();

        System.out.print("Even numbers: ");
        for (int index = 0; index < evenIndex; index++) {
            System.out.print(evenNumbers[index] + " ");
        }
        System.out.println();
        input.close();
    }
}
