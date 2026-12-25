// Program 13: Find the side of a square from its perimeter
import java.util.Scanner;

public class L1SquareSide {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Store the number of sides and read the perimeter.
        int numberOfSides = 4;
        System.out.print("Enter perimeter of square: ");
        double perimeter = input.nextDouble();

        // Calculate the length of one side.
        double side = perimeter / numberOfSides;

        System.out.println("The length of the side is " + side
                + " whose perimeter is " + perimeter);

        input.close();
    }
}
