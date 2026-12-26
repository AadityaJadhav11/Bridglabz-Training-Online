import java.util.Scanner;

public class FirstRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of batch codes: ");
        int size = sc.nextInt();

        int[] codes = new int[size];
        System.out.println("Enter batch codes:");

        for (int i = 0; i < size; i++) {
            codes[i] = sc.nextInt();
        }

        boolean found = false;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < i; j++) {
                if (codes[i] == codes[j]) {
                    System.out.println("First Repeat Found: " + codes[i]
                            + " (at Position " + (i + 1) + ")");
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No Repeating Element Found");
        }

        sc.close();
    }
}
