import java.util.Scanner;

// Performs integer arithmetic operations and demonstrates operator precedence.
public class L2IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = input.nextInt();

        System.out.print("Enter b: ");
        int b = input.nextInt();

        System.out.print("Enter c: ");
        int c = input.nextInt();

        int firstResult = a + b * c;
        int secondResult = a * b + c;

        System.out.println("a + b * c = " + firstResult);
        System.out.println("a * b + c = " + secondResult);

        if (b != 0) {
            int thirdResult = c + a / b;
            int fourthResult = a % b + c;
            System.out.println("c + a / b = " + thirdResult);
            System.out.println("a % b + c = " + fourthResult);
        } else {
            System.out.println("The expressions involving division or modulus by b cannot be calculated because b is zero.");
        }

        input.close();
    }
}
