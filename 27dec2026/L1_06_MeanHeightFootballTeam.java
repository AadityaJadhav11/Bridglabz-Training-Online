import java.util.Scanner;

/**
 * Level 1 - Program 6: MeanHeightFootballTeam
 * Complete solution following the lab PDF instructions.
 */
class L1_06_MeanHeightFootballTeam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int playerCount = 11;
        double[] heights = new double[playerCount];
        double totalHeight = 0.0;

        // Read and validate the heights of all 11 players.
        for (int index = 0; index < heights.length; index++) {
            System.out.print("Enter height of player " + (index + 1) + ": ");
            double height = input.nextDouble();
            while (height <= 0.0) {
                System.out.print("Invalid height. Enter a positive height: ");
                height = input.nextDouble();
            }
            heights[index] = height;
            totalHeight += heights[index];
        }

        // Calculate and display the mean height.
        double meanHeight = totalHeight / heights.length;
        System.out.println("Mean height of the team = " + meanHeight);
        input.close();
    }
}
