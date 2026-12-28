import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour (0-23): ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute (0-59): ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59 || duration < 0) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        int totalMinutes = hour * 60 + minute + duration;
        int daysAhead = totalMinutes / 1440;
        int arrivalMinutes = totalMinutes % 1440;

        int arrivalHour = arrivalMinutes / 60;
        int arrivalMinute = arrivalMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day(s))%n",
                arrivalHour, arrivalMinute, daysAhead);

        sc.close();
    }
}
