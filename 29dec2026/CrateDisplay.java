import java.util.Scanner;

public class CrateDisplay {
    public static int calculateCrates(int tiers) {
        if (tiers == 0) {
            return 0;
        }
        return tiers + calculateCrates(tiers - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter fruit name (Apples/Oranges): ");
        String fruitName = input.next();

        System.out.print("Enter number of tiers: ");
        int tiers = input.nextInt();

        double costPerCrate;

        if (fruitName.equalsIgnoreCase("Apples")) {
            costPerCrate = 250.00;
        } else if (fruitName.equalsIgnoreCase("Oranges")) {
            costPerCrate = 180.00;
        } else {
            System.out.println("Invalid fruit name.");
            input.close();
            return;
        }

        int totalCrates = calculateCrates(tiers);
        double totalValue = totalCrates * costPerCrate;

        System.out.printf("Display: %s (%d Tiers) -> Total Crates: %d"
                        + " | Total Value: Rs %.2f%n",
                fruitName, tiers, totalCrates, totalValue);

        input.close();
    }
}
