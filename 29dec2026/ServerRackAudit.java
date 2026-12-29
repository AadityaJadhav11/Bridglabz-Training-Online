import java.util.Scanner;

public class ServerRackAudit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of servers: ");
        int serverCount = input.nextInt();

        int[] machineIds = new int[serverCount];
        String[] serverTypes = new String[serverCount];
        double[] hourlyRates = new double[serverCount];

        int computeCount = 0;
        int storageCount = 0;
        int graphicsCount = 0;
        double totalHourlyCost = 0.0;

        System.out.println("Enter server type (Compute/Storage/Graphics)"
                + " and machine ID in ascending ID order:");

        for (int i = 0; i < serverCount; i++) {
            System.out.print("Server " + (i + 1) + " type: ");
            serverTypes[i] = input.next();

            System.out.print("Machine ID: ");
            machineIds[i] = input.nextInt();

            if (serverTypes[i].equalsIgnoreCase("Compute")) {
                computeCount++;
                hourlyRates[i] = 5.00;
            } else if (serverTypes[i].equalsIgnoreCase("Storage")) {
                storageCount++;
                hourlyRates[i] = 3.00;
            } else if (serverTypes[i].equalsIgnoreCase("Graphics")) {
                graphicsCount++;
                hourlyRates[i] = 22.00;
            } else {
                System.out.println("Invalid server type.");
                input.close();
                return;
            }

            totalHourlyCost += hourlyRates[i];
        }

        System.out.printf("Rack Summary -> Compute: %d | Storage: %d"
                        + " | Graphics: %d | Hourly Cost: Rs %.2f%n",
                computeCount, storageCount, graphicsCount, totalHourlyCost);

        System.out.print("Enter machine ID to search: ");
        int searchId = input.nextInt();

        // Binary search (half-split search) in the sorted machine IDs.
        int left = 0;
        int right = serverCount - 1;
        int foundIndex = -1;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (machineIds[middle] == searchId) {
                foundIndex = middle;
                break;
            } else if (machineIds[middle] < searchId) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        if (foundIndex != -1) {
            System.out.printf("Lookup Machine %d: %s Server -> Rs %.2f/hr%n",
                    searchId, serverTypes[foundIndex], hourlyRates[foundIndex]);
        } else {
            System.out.println("Machine ID " + searchId + " not found.");
        }

        input.close();
    }
}
