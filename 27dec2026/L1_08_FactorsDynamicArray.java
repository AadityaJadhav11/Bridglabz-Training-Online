import java.util.Scanner;

/**
 * Level 1 - Program 8: FactorsDynamicArray
 * Complete solution following the lab PDF instructions.
 */
class L1_08_FactorsDynamicArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate the input.
        if (number <= 0) {
            System.out.println("Invalid number. Enter a positive integer.");
            input.close();
            return;
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find all factors and expand the array whenever it becomes full.
        for (int candidate = 1; candidate <= number; candidate++) {
            if (number % candidate == 0) {
                if (index == factors.length) {
                    int newSize = factors.length * 2;
                    int[] temporary = new int[newSize];
                    for (int copyIndex = 0; copyIndex < factors.length; copyIndex++) {
                        temporary[copyIndex] = factors[copyIndex];
                    }
                    factors = temporary;
                }
                factors[index] = candidate;
                index++;
            }
        }

        // Display the factors.
        System.out.print("Factors of " + number + ": ");
        for (int factorIndex = 0; factorIndex < index; factorIndex++) {
            System.out.print(factors[factorIndex] + " ");
        }
        System.out.println();
        input.close();
    }
}
