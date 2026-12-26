// Leap year check: part 1 multiple if-else, part 2 single if
import java.util.Scanner;

class L3_Q01_LeapYear {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read year from the user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // The Gregorian calendar starts in 1582
        int firstGregorianYear = 1582;
        if (year < firstGregorianYear) {
            System.out.println("Please enter a year >= " + firstGregorianYear);
            return;
        }

        // Part 1: multiple if-else statements
        if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Part 2
        // Single if condition with logical operators
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Close the Scanner
        input.close();
    }
}
