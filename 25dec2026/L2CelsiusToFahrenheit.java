import java.util.Scanner;

// Converts a temperature from Celsius to Fahrenheit.
public class L2CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheitScale = 9.0 / 5.0;
        double fahrenheitOffset = 32.0;
        double fahrenheitResult = (celsius * fahrenheitScale) + fahrenheitOffset;

        System.out.println("The " + celsius + " Celsius is " +
                fahrenheitResult + " Fahrenheit.");

        input.close();
    }
}
