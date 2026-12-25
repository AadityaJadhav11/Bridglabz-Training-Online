import java.util.Scanner;

// Performs arithmetic operations using double values.
public class L2DoubleOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = input.nextDouble();

        System.out.print("Enter b: ");
        double b = input.nextDouble();

        System.out.print("Enter c: ");
        double c = input.nextDouble();

        double firstResult = a + b * c;
        double secondResult = a * b + c;

        System.out.println("a + b * c = " + firstResult);
        System.out.println("a * b + c = " + secondResult);

        if (b != 0.0) {
            double thirdResult = c + a / b;
            double fourthResult = a % b + c;
            System.out.println("c + a / b = " + thirdResult);
            System.out.println("a % b + c = " + fourthResult);
        } else {
            System.out.println("The expressions involving division or modulus by b cannot be calculated because b is zero.");
        }

        input.close();
    }
}
