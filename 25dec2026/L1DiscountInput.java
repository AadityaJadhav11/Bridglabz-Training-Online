// Program 9: Calculate discounted fee using keyboard input
import java.util.Scanner;

public class L1DiscountInput {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Store the percentage base and read the fee details.
        double percentageBase = 100.0;
        System.out.print("Enter student fee: ");
        double fee = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        // Calculate the discount and final fee.
        double discount = (fee * discountPercent) / percentageBase;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + finalFee);

        input.close();
    }
}
