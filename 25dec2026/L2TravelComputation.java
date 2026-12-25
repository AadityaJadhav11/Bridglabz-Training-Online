import java.util.Scanner;

// Computes total travel distance and time for a journey via an intermediate city.
public class L2TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveller name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter intermediate city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " in miles: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " in miles: ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter hours from " + fromCity + " to " + viaCity + ": ");
        int hoursFromToVia = input.nextInt();

        System.out.print("Enter minutes for the first part of the journey: ");
        int minutesFromToVia = input.nextInt();

        System.out.print("Enter hours from " + viaCity + " to " + toCity + ": ");
        int hoursViaToFinalCity = input.nextInt();

        System.out.print("Enter minutes for the second part of the journey: ");
        int minutesViaToFinalCity = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        int minutesPerHour = 60;
        int timeFromToVia = hoursFromToVia * minutesPerHour + minutesFromToVia;
        int timeViaToFinalCity = hoursViaToFinalCity * minutesPerHour + minutesViaToFinalCity;
        int totalTimeMinutes = timeFromToVia + timeViaToFinalCity;
        int totalHours = totalTimeMinutes / minutesPerHour;
        int remainingMinutes = totalTimeMinutes % minutesPerHour;

        System.out.println("The total distance travelled by " + name +
                " from " + fromCity + " to " + toCity + " via " + viaCity +
                " is " + totalDistance + " miles.");
        System.out.println("The total time taken is " + totalHours +
                " hours and " + remainingMinutes + " minutes.");

        input.close();
    }
}
