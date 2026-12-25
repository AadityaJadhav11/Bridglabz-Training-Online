// Program 3: Convert 10.8 kilometers into miles
public class L1KilometerToMiles {
    public static void main(String[] args) {
        // Store the given distance and conversion factor.
        double kilometers = 10.8;
        double kilometersPerMile = 1.6;

        // Convert kilometers into miles.
        double miles = kilometers / kilometersPerMile;

        System.out.println("The distance " + kilometers
                + " km in miles is " + miles);
    }
}
