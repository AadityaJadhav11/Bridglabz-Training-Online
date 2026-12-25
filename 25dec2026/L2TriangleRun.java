import java.util.Scanner;

// Calculates how many triangular-park rounds are needed to complete a 5 km run.
public class L2TriangleRun {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first side of the park in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter the second side of the park in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter the third side of the park in meters: ");
        double side3 = input.nextDouble();

        double parkPerimeter = side1 + side2 + side3;
        double targetDistanceKilometers = 5.0;
        double metersPerKilometer = 1000.0;
        double targetDistanceMeters = targetDistanceKilometers * metersPerKilometer;

        if (side1 > 0.0 && side2 > 0.0 && side3 > 0.0 &&
                side1 + side2 > side3 && side1 + side3 > side2 &&
                side2 + side3 > side1) {
            double exactRounds = targetDistanceMeters / parkPerimeter;
            double completeRoundsRequired = Math.ceil(exactRounds);

            System.out.println("The total number of rounds is " + exactRounds +
                    " (approximately).");
            System.out.println("The athlete must complete " +
                    (long) completeRoundsRequired +
                    " full rounds to cover at least 5 km.");
        } else {
            System.out.println("The entered sides do not form a valid triangle.");
        }

        input.close();
    }
}
