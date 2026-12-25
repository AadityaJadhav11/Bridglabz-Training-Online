
public class HollowDiamond {
    public static void main(String[] args) {

        int halfHeight = 4;

        // Upper half
        for (int row = 1; row <= halfHeight; row++) {
            printRow(row, halfHeight);
        }

        // Lower half
        for (int row = halfHeight - 1; row >= 1; row--) {
            printRow(row, halfHeight);
        }
    }

    static void printRow(int row, int halfHeight) {

        // Leading spaces
        for (int i = 1; i <= halfHeight - row; i++) {
            System.out.print(" ");
        }

        if (row == 1) {
            System.out.print("*");
        } else {
            System.out.print("*");

            // Inner hollow spaces
            for (int i = 1; i <= 2 * row - 3; i++) {
                System.out.print(" ");
            }

            System.out.print("*");
        }

        System.out.println();
    }
}
