import java.util.Scanner;

public class MagicSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];

        System.out.println("Enter the 9 elements of the grid:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int target = grid[0][0] + grid[0][1] + grid[0][2];
        boolean isMagic = true;

        for (int i = 0; i < 3; i++) {
            int rowSum = 0;
            for (int j = 0; j < 3; j++) {
                rowSum = rowSum + grid[i][j];
            }

            if (rowSum != target) {
                isMagic = false;
                break;
            }
        }

        if (isMagic) {
            for (int j = 0; j < 3; j++) {
                int columnSum = 0;
                for (int i = 0; i < 3; i++) {
                    columnSum = columnSum + grid[i][j];
                }

                if (columnSum != target) {
                    isMagic = false;
                    break;
                }
            }
        }

        if (isMagic) {
            int diagonal1 = 0;
            int diagonal2 = 0;

            for (int i = 0; i < 3; i++) {
                diagonal1 = diagonal1 + grid[i][i];
                diagonal2 = diagonal2 + grid[i][2 - i];
            }

            if (diagonal1 != target || diagonal2 != target) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Magic Square Check: Not Magic");
        }

        sc.close();
    }
}
