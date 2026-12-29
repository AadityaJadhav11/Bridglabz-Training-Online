import java.util.Scanner;

public class BusDepotFleet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of vehicles: ");
        int vehicleCount = input.nextInt();

        String[] vehicleTypes = new String[vehicleCount];
        String[] registrationCodes = new String[vehicleCount];
        int[] mileages = new int[vehicleCount];

        int busCount = 0;
        int truckCount = 0;

        for (int i = 0; i < vehicleCount; i++) {
            System.out.println("Vehicle " + (i + 1));
            System.out.print("Enter type (Bus/Truck): ");
            vehicleTypes[i] = input.next();
            System.out.print("Enter registration code: ");
            registrationCodes[i] = input.next();
            System.out.print("Enter mileage in km: ");
            mileages[i] = input.nextInt();

            if (vehicleTypes[i].equalsIgnoreCase("Bus")) {
                busCount++;
            } else if (vehicleTypes[i].equalsIgnoreCase("Truck")) {
                truckCount++;
            }
        }

        // Sort all vehicle details by mileage using adjacent swaps.
        for (int i = 0; i < vehicleCount - 1; i++) {
            for (int j = 0; j < vehicleCount - 1 - i; j++) {
                if (mileages[j] > mileages[j + 1]) {
                    int tempMileage = mileages[j];
                    mileages[j] = mileages[j + 1];
                    mileages[j + 1] = tempMileage;

                    String tempCode = registrationCodes[j];
                    registrationCodes[j] = registrationCodes[j + 1];
                    registrationCodes[j + 1] = tempCode;

                    String tempType = vehicleTypes[j];
                    vehicleTypes[j] = vehicleTypes[j + 1];
                    vehicleTypes[j + 1] = tempType;
                }
            }
        }

        System.out.println("Fleet Counts -> Buses: " + busCount
                + " | Trucks: " + truckCount);
        System.out.println("Ordered by Mileage:");

        for (int i = 0; i < vehicleCount; i++) {
            System.out.println((i + 1) + ". [" + registrationCodes[i]
                    + "] " + mileages[i] + " km");
        }

        input.close();
    }
}
