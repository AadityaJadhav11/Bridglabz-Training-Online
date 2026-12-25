// Program 12: Calculate triangle area in square inches and square centimeters
import java.util.Scanner;

public class L1TriangleArea {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Store the area and unit conversion factors.
        double half = 0.5;
        double squareCmPerSquareInch = 6.4516;

        // Read base and height in inches.
        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        // Calculate the area in square inches and convert it into square centimeters.
        double areaSquareInches = half * base * height;
        double areaSquareCm = areaSquareInches * squareCmPerSquareInch;

        System.out.println("The area of triangle in square inches is "
                + areaSquareInches + " and in square centimeters is " + areaSquareCm);

        input.close();
    }
}
