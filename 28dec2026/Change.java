import java.util.Scanner;

public class Change {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount paid (Rs): ");
        int paid = sc.nextInt();

        System.out.print("Enter ticket fare (Rs): ");
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Paid amount is less than ticket fare.");
            sc.close();
            return;
        }

        int change = paid - fare;
        int remaining = change;
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);
        System.out.print("Notes and coins: ");

        boolean first = true;
        for (int denomination : denominations) {
            int count = remaining / denomination;

            if (count > 0) {
                if (!first) {
                    System.out.print(" | ");
                }
                System.out.print(denomination + "x" + count);
                first = false;
                remaining %= denomination;
            }
        }

        System.out.println();
        sc.close();
    }
}
