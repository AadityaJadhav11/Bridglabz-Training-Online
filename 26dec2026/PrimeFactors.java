import java.util.ArrayList;
import java.util.Scanner;

public class PrimeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number: ");
        int number = sc.nextInt();

        ArrayList<Integer> factors = new ArrayList<>();
        int n = number;

        for (int d = 2; d <= n / d; d++) {
            while (n % d == 0) {
                factors.add(d);
                n = n / d;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors of " + number + ": " + factors);
        sc.close();
    }
}
