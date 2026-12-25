import java.util.Scanner;

// Swaps the values of two numbers using a temporary variable.
public class L2SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter the second number: ");
        double number2 = input.nextDouble();

        double temporaryNumber = number1;
        number1 = number2;
        number2 = temporaryNumber;

        System.out.println("The swapped numbers are " +
                number1 + " and " + number2);

        input.close();
    }
}
