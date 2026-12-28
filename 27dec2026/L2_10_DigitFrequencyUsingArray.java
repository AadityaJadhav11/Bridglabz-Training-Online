import java.util.Scanner;

/**
 * Level 2 - Program 10: DigitFrequencyUsingArray
 * Complete solution following the lab PDF instructions.
 */
class L2_10_DigitFrequencyUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        String numberText = input.next();

        // Validate the number.
        if (!numberText.matches("\\\\d+")) {
            System.out.println("Invalid number. Enter a non-negative integer.");
            input.close();
            return;
        }

        int digitCount = numberText.length();
        int[] digits = new int[digitCount];
        int[] frequency = new int[10];

        // Store digits and count their frequency.
        for (int index = 0; index < digitCount; index++) {
            int digit = numberText.charAt(index) - '0';
            digits[index] = digit;
            frequency[digits[index]]++;
        }

        // Display the frequency of each digit that occurs in the number.
        for (int digit = 0; digit < frequency.length; digit++) {
            if (frequency[digit] > 0) {
                System.out.println("Frequency of " + digit + " = " + frequency[digit]);
            }
        }
        input.close();
    }
}
