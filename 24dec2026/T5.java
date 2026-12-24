public class T5 {
    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5};

        int currentSum = a[0];
        int maxSum = a[0];

        for (int i = 1; i < a.length; i++) {
            currentSum = Math.max(a[i], currentSum + a[i]);

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);
    }
}