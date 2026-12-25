// Program 4: Calculate profit and profit percentage
public class L1ProfitCalculation {
    public static void main(String[] args) {
        // Store the cost price and selling price.
        double costPrice = 129.0;
        double sellingPrice = 191.0;
        double percentageMultiplier = 100.0;

        // Calculate profit and profit percentage.
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * percentageMultiplier;

        // Display the result using one print statement.
        System.out.println("The Cost Price is INR " + costPrice
                + " and Selling Price is INR " + sellingPrice
                + "\n\nThe Profit is INR " + profit
                + " and the Profit Percentage is " + profitPercentage);
    }
}
