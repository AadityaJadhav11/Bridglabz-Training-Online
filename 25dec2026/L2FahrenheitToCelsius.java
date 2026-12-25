import java.util.Scanner;

// Converts a temperature from Fahrenheit to Celsius.
public class L2FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double fahrenheitOffset = 32.0;
        double celsiusScale = 5.0 / 9.0;
        double celsiusResult = (fahrenheit - fahrenheitOffset) * celsiusScale;

        System.out.println("The " + fahrenheit + " Fahrenheit is " +
                celsiusResult + " Celsius.");

        input.close();
    }
}
