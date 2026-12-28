import java.util.Scanner;

/**
 * Level 1 - Program 5: MultiplicationTableSixToNine
 * Complete solution following the lab PDF instructions.
 */
class L1_05_MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int firstMultiplier = 6;
        int lastMultiplier = 9;
        int[] multiplicationResult = new int[lastMultiplier - firstMultiplier + 1];

        // Calculate and store the products for multipliers 6 through 9.
        for (int multiplier = firstMultiplier; multiplier <= lastMultiplier; multiplier++) {
            multiplicationResult[multiplier - firstMultiplier] = number * multiplier;
        }

        // Display the stored multiplication results.
        for (int index = 0; index < multiplicationResult.length; index++) {
            int multiplier = firstMultiplier + index;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[index]);
        }
        input.close();
    }
}
