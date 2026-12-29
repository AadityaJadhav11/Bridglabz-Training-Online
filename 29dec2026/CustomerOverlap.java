import java.util.Scanner;

public class CustomerOverlap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean[] cityMallVisitors = new boolean[51];

        System.out.print("Enter number of CityMall visitors: ");
        int cityMallCount = input.nextInt();

        System.out.println("Enter CityMall customer IDs (1 to 50):");
        for (int i = 0; i < cityMallCount; i++) {
            int customerId = input.nextInt();
            if (customerId >= 1 && customerId <= 50) {
                cityMallVisitors[customerId] = true;
            }
        }

        System.out.print("Enter number of Airport visitors: ");
        int airportCount = input.nextInt();

        int[] airportVisitors = new int[airportCount];
        System.out.println("Enter Airport customer IDs (1 to 50):");
        for (int i = 0; i < airportCount; i++) {
            airportVisitors[i] = input.nextInt();
        }

        System.out.print("Dual-Branch Customers: [");
        boolean firstMatch = true;

        for (int i = 0; i < airportCount; i++) {
            int customerId = airportVisitors[i];

            if (customerId >= 1 && customerId <= 50
                    && cityMallVisitors[customerId]) {
                boolean alreadyPrinted = false;

                for (int j = 0; j < i; j++) {
                    if (airportVisitors[j] == customerId) {
                        alreadyPrinted = true;
                        break;
                    }
                }

                if (!alreadyPrinted) {
                    if (!firstMatch) {
                        System.out.print(", ");
                    }
                    System.out.print(customerId);
                    firstMatch = false;
                }
            }
        }

        System.out.println("]");
        input.close();
    }
}
