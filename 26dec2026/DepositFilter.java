1import java.util.Scanner;

public class DepositFilter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of deposits: ");
        int size = sc.nextInt();

        int total = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter deposit amount: ");
            int amount = sc.nextInt();

            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            System.out.println("Counted slip: Rs " + amount);
            total = total + amount;
        }

        System.out.println("Audited Valid Total: Rs " + total);
        sc.close();
    }
}
