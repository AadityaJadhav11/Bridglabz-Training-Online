import java.util.Scanner;

public class GridPerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];

        System.out.println("Enter grid values row by row:");
        for (int i = 0; i < rows; i++) {
            System.out.print("Enter " + cols + " values for row " + (i + 1) + ": ");
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int borderSum = 0;
        int interiorSum = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    borderSum += grid[i][j];
                } else {
                    interiorSum += grid[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum : " + interiorSum);

        sc.close();
    }
}
