import java.util.Scanner;
import java.util.ArrayList;

public class UniqueOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements in Shelf A: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.println("Enter " + n + " sorted elements for Shelf A:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter number of elements in Shelf B: ");
        int m = sc.nextInt();
        int[] b = new int[m];

        System.out.println("Enter " + m + " sorted elements for Shelf B:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        ArrayList<Integer> shared = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < n && j < m) {
            if (a[i] == b[j]) {
                if (shared.isEmpty() || shared.get(shared.size() - 1) != a[i]) {
                    shared.add(a[i]);
                }
                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + shared);

        sc.close();
    }
}
