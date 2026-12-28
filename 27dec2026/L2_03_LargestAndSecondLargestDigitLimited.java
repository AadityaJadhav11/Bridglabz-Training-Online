import java.util.Scanner;

/**
 * Level 2 - Program 3: LargestAndSecondLargestDigitLimited
 * Complete solution following the lab PDF instructions.
 */
class L2_03_LargestAndSecondLargestDigitLimited {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long number = input.nextLong();

        // Validate input.
        if (number < 0) {
            System.out.println("Invalid number. Enter a non-negative integer.");
            input.close();
            return;
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        long workingNumber = number;

        // Store at most ten digits, as required in this version of the exercise.
        if (workingNumber == 0) {
            digits[index] = 0;
            index++;
        }
        while (workingNumber != 0 && index < maxDigit) {
            digits[index] = (int) (workingNumber % 10);
            workingNumber /= 10;
            index++;
        }

        // Find the largest and second-largest distinct digits.
        int largest = -1;
        int secondLargest = -1;
        for (int digitIndex = 0; digitIndex < index; digitIndex++) {
            int digit = digits[digitIndex];
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }

        System.out.println("Largest digit = " + largest);
        if (secondLargest == -1) {
            System.out.println("Second-largest distinct digit does not exist.");
        } else {
            System.out.println("Second-largest digit = " + secondLargest);
        }
        input.close();
    }
}
