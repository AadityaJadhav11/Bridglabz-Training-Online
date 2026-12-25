import java.util.Scanner;

// Divides chocolates equally among children and calculates the remainder.
public class L2ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of chocolates: ");
        int numberOfChocolates = input.nextInt();

        System.out.print("Enter the number of children: ");
        int numberOfChildren = input.nextInt();

        if (numberOfChocolates >= 0 && numberOfChildren > 0) {
            int chocolatesPerChild = numberOfChocolates / numberOfChildren;
            int remainingChocolates = numberOfChocolates % numberOfChildren;

            System.out.println("The number of chocolates each child gets is " +
                    chocolatesPerChild +
                    " and the number of remaining chocolates are " +
                    remainingChocolates);
        } else {
            System.out.println("Enter a non-negative number of chocolates and at least one child.");
        }

        input.close();
    }
}
