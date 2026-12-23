public class R4 {
    public static void main(String[] args) {

        int[][] numbers = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < 3; i++) {
            primarySum = primarySum + numbers[i][i];

            secondarySum = secondarySum + numbers[i][2 - i];
        }

        System.out.println("Primary Diagonal  : " + primarySum);
        System.out.println("Secondary Diagonal: " + secondarySum);
    }
}