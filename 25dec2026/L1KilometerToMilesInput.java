// Program 8: Convert kilometers into miles using keyboard input
import java.util.Scanner;

public class L1KilometerToMilesInput {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Store the conversion factor and read the distance.
        double kilometersPerMile = 1.6;
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        // Convert kilometers into miles.
        double miles = km / kilometersPerMile;

        System.out.println("The total miles is " + miles
                + " mile for the given " + km + " km");

        input.close();
    }
}
