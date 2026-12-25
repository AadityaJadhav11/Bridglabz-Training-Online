// Program 15: Calculate the total purchase price
import java.util.Scanner;

public class L1PurchasePrice {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Read the unit price and quantity.
        System.out.print("Enter unit price of item: ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        // Calculate and display the total purchase price.
        double totalPrice = unitPrice * quantity;
        System.out.println("The total purchase price is INR " + totalPrice
                + " if the quantity " + quantity
                + " and unit price is INR " + unitPrice);

        input.close();
    }
}
