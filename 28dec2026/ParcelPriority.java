import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is the parcel fragile? (Yes/No): ");
        String fragile = sc.next();

        System.out.print("Is the parcel perishable? (Yes/No): ");
        String perishable = sc.next();

        System.out.print("Is express delivery selected? (Yes/No): ");
        String express = sc.next();

        System.out.print("Enter delivery distance in km: ");
        int distance = sc.nextInt();

        int score = 0;

        if (fragile.equalsIgnoreCase("Yes")) {
            score += 40;
        }
        if (perishable.equalsIgnoreCase("Yes")) {
            score += 50;
        }
        if (express.equalsIgnoreCase("Yes")) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);

        sc.close();
    }
}
