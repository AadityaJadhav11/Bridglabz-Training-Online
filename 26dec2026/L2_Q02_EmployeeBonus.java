// Employee bonus based on years of service
import java.util.Scanner;

class L2_Q02_EmployeeBonus {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read salary from the user
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        // Read yearsOfService from the user
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Bonus rules
        double bonusRate = 0.05;
        int minimumYears = 5;
        double bonus = 0.0;

        // Bonus only for more than 5 years of service
        if (yearsOfService > minimumYears) {
            bonus = salary * bonusRate;
        }
        System.out.println("Bonus amount is " + bonus);

        // Close the Scanner
        input.close();
    }
}
