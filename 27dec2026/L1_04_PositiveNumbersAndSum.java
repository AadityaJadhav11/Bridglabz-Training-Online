import java.util.Scanner;

/**
 * Level 1 - Program 4: PositiveNumbersAndSum
 * Complete solution following the lab PDF instructions.
 */
class L1_04_PositiveNumbersAndSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int maximumValues = 10;
        double[] numbers = new double[maximumValues];
        double total = 0.0;
        int index = 0;

        // Read positive numbers until zero, a negative value, or the array limit.
        while (true) {
            if (index == numbers.length) {
                System.out.println("Maximum of " + maximumValues + " values reached.");
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double enteredNumber = input.nextDouble();
            if (enteredNumber <= 0.0) {
                break;
            }
            numbers[index] = enteredNumber;
            index++;
        }

        // Calculate and display the entered values and their sum.
        System.out.println("Entered numbers:");
        for (int position = 0; position < index; position++) {
            System.out.println(numbers[position]);
            total += numbers[position];
        }
        System.out.println("Sum = " + total);
        input.close();
    }
}
