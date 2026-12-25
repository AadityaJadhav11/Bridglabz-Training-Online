// Program 6: Calculate the discounted course fee
public class L1DiscountCalculation {
    public static void main(String[] args) {
        // Store the fee, discount percentage and percentage base.
        double fee = 125000.0;
        double discountPercent = 10.0;
        double percentageBase = 100.0;

        // Calculate the discount and final fee.
        double discount = (fee * discountPercent) / percentageBase;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + finalFee);
    }
}
