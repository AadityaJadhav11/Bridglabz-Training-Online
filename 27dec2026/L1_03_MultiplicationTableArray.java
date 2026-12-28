import java.util.Scanner;

/**
 * Level 1 - Program 3: MultiplicationTableArray
 * Complete solution following the lab PDF instructions.
 */
class L1_03_MultiplicationTableArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int tableLimit = 10;
        int[] multiplicationTable = new int[tableLimit];

        // Store multiplication results from 1 to 10.
        for (int multiplier = 1; multiplier <= multiplicationTable.length; multiplier++) {
            multiplicationTable[multiplier - 1] = number * multiplier;
        }

        // Display the multiplication table.
        for (int index = 0; index < multiplicationTable.length; index++) {
            int multiplier = index + 1;
            System.out.println(number + " * " + multiplier + " = " + multiplicationTable[index]);
        }
        input.close();
    }
}
