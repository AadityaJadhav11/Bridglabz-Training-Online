// Program 10: Convert height from centimeters into feet and inches
import java.util.Scanner;

public class L1HeightConversion {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Store the conversion factors.
        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;

        // Read the height in centimeters.
        System.out.print("Enter your height in centimeters: ");
        double heightCm = input.nextDouble();

        // Convert centimeters into inches, then calculate feet and remaining inches.
        double totalInches = heightCm / centimetersPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches - (feet * inchesPerFoot);

        System.out.println("Your Height in cm is " + heightCm
                + " while in feet is " + feet
                + " and inches is " + remainingInches);

        input.close();
    }
}
