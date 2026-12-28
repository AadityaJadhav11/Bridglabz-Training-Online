import java.util.Scanner;

/**
 * Level 2 - Program 5: ReverseNumberUsingArray
 * Complete solution following the lab PDF instructions.
 */
class L2_05_ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        String numberText = input.next();

        // Validate input so the digits can be stored safely.
        if (!numberText.matches("\\\\d+")) {
            System.out.println("Invalid number. Enter a non-negative integer.");
            input.close();
            return;
        }

        int digitCount = numberText.length();
        int[] digits = new int[digitCount];
        int[] reversedDigits = new int[digitCount];

        // Store the digits in an array.
        for (int index = 0; index < digitCount; index++) {
            digits[index] = numberText.charAt(digitCount - 1 - index) - '0';
        }

        // Copy the digits into a second array in reverse order.
        for (int index = 0; index < digitCount; index++) {
            reversedDigits[index] = digits[digitCount - 1 - index];
        }

        // Display the reversed number from the reversed array.
        System.out.print("Reversed number = ");
        for (int index = reversedDigits.length - 1; index >= 0; index--) {
            System.out.print(reversedDigits[index]);
        }
        System.out.println();
        input.close();
    }
}
