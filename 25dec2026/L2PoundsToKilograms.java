import java.util.Scanner;

// Converts a person's weight from pounds to kilograms.
public class L2PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        double poundsPerKilogram = 2.2;
        double weightInKilograms = weightInPounds / poundsPerKilogram;

        System.out.println("The weight of the person in pound is " +
                weightInPounds + " and in kg is " + weightInKilograms);

        input.close();
    }
}
