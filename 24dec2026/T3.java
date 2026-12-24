public class T3 {
    public static void main(String[] args) {
        int[][] a = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int n = 3;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int minCol = 0;

            for (int j = 1; j < n; j++) {
                if (a[i][j] < a[i][minCol]) {
                    minCol = j;
                }
            }

            boolean isMax = true;

            for (int k = 0; k < n; k++) {
                if (a[k][minCol] > a[i][minCol]) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + a[i][minCol]
                    + " at (Row " + (i + 1)
                    + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}