import java.util.Scanner;

/**
 * Level 2 - Program 4: LargestAndSecondLargestDigitDynamic
 * Complete solution following the lab PDF instructions.
 */
class L2_04_LargestAndSecondLargestDigitDynamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        String numberText = input.next();

        // Validate that the input contains only digits.
        if (!numberText.matches("\\\\d+")) {
            System.out.println("Invalid number. Enter a non-negative integer.");
            input.close();
            return;
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Store every digit and grow the array by ten when it becomes full.
        for (int position = numberText.length() - 1; position >= 0; position--) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temporary = new int[maxDigit];
                for (int copyIndex = 0; copyIndex < digits.length; copyIndex++) {
                    temporary[copyIndex] = digits[copyIndex];
                }
                digits = temporary;
            }
            digits[index] = numberText.charAt(position) - '0';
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
