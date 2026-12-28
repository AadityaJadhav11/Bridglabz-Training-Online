import java.util.Scanner;

/**
 * Level 1 - Program 2: NumberClassificationAndComparison
 * Complete solution following the lab PDF instructions.
 */
class L1_01_NumberClassificationAndComparison {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberCount = 5;
        int[] numbers = new int[numberCount];

        // Read five integers.
        for (int index = 0; index < numbers.length; index++) {
            System.out.print("Enter number " + (index + 1) + ": ");
            numbers[index] = input.nextInt();
        }

        // Classify each number.
        for (int index = 0; index < numbers.length; index++) {
            int number = numbers[index];
            if (number > 0) {
                if (number % 2 == 0) {
                    System.out.println(number + " is positive and even.");
                } else {
                    System.out.println(number + " is positive and odd.");
                }
            } else if (number < 0) {
                System.out.println(number + " is negative.");
            } else {
                System.out.println(number + " is zero.");
            }
        }

        // Compare the first and last array elements.
        int firstNumber = numbers[0];
        int lastNumber = numbers[numbers.length - 1];
        if (firstNumber == lastNumber) {
            System.out.println("First and last elements are equal.");
        } else if (firstNumber > lastNumber) {
            System.out.println("First element is greater than the last element.");
        } else {
            System.out.println("First element is less than the last element.");
        }
        input.close();
    }
}
