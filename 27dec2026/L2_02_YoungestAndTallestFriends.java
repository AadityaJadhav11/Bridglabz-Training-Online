import java.util.Scanner;

/**
 * Level 2 - Program 2: YoungestAndTallestFriends
 * Complete solution following the lab PDF instructions.
 */
class L2_02_YoungestAndTallestFriends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Read and validate age and height for each friend.
        for (int index = 0; index < names.length; index++) {
            System.out.println("Enter details for " + names[index]);
            System.out.print("Age: ");
            ages[index] = input.nextInt();
            System.out.print("Height: ");
            heights[index] = input.nextDouble();

            while (ages[index] < 0 || heights[index] <= 0.0) {
                System.out.println("Invalid age or height. Please enter the details again.");
                System.out.print("Age: ");
                ages[index] = input.nextInt();
                System.out.print("Height: ");
                heights[index] = input.nextDouble();
            }
        }

        // Find the youngest and tallest friends by traversing the arrays.
        int youngestIndex = 0;
        int tallestIndex = 0;
        for (int index = 1; index < names.length; index++) {
            if (ages[index] < ages[youngestIndex]) {
                youngestIndex = index;
            }
            if (heights[index] > heights[tallestIndex]) {
                tallestIndex = index;
            }
        }

        // Display the results.
        System.out.println("Youngest friend: " + names[youngestIndex]
                + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest friend: " + names[tallestIndex]
                + " (Height: " + heights[tallestIndex] + ")");
        input.close();
    }
}
