// Program 14: Convert distance in feet into yards and miles
import java.util.Scanner;

public class L1FeetConversion {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Store the conversion factors and read the distance in feet.
        double feetPerYard = 3.0;
        double yardsPerMile = 1760.0;

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Convert feet into yards and then yards into miles.
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance " + distanceInFeet + " feet is "
                + distanceInYards + " yards and " + distanceInMiles + " miles");

        input.close();
    }
}
