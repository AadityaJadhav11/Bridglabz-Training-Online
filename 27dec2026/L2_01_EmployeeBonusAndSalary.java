import java.util.Scanner;

/**
 * Level 2 - Program 1: EmployeeBonusAndSalary
 * Complete solution following the lab PDF instructions.
 */
class L2_01_EmployeeBonusAndSalary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int employeeCount = 10;
        double[] salary = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonus = new double[employeeCount];
        double[] newSalary = new double[employeeCount];
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Read and validate salary and years of service for all employees.
        for (int index = 0; index < employeeCount; index++) {
            System.out.println("Employee " + (index + 1));
            System.out.print("Enter old salary: ");
            double enteredSalary = input.nextDouble();
            System.out.print("Enter years of service: ");
            double enteredService = input.nextDouble();

            while (enteredSalary < 0.0 || enteredService < 0.0) {
                System.out.println("Invalid input. Salary and service years cannot be negative.");
                System.out.print("Enter old salary: ");
                enteredSalary = input.nextDouble();
                System.out.print("Enter years of service: ");
                enteredService = input.nextDouble();
            }
            salary[index] = enteredSalary;
            yearsOfService[index] = enteredService;
        }

        // Calculate bonus and totals. The PDF does not specify exactly five years;
        // the 2% rate is applied to five years or less.
        for (int index = 0; index < employeeCount; index++) {
            double bonusRate = yearsOfService[index] > 5.0 ? 0.05 : 0.02;
            bonus[index] = salary[index] * bonusRate;
            newSalary[index] = salary[index] + bonus[index];
            totalBonus += bonus[index];
            totalOldSalary += salary[index];
            totalNewSalary += newSalary[index];

            System.out.println("Employee " + (index + 1)
                    + ": Old Salary = " + salary[index]
                    + ", Bonus = " + bonus[index]
                    + ", New Salary = " + newSalary[index]);
        }

        // Display company totals.
        System.out.println("Total bonus payout = " + totalBonus);
        System.out.println("Total old salary = " + totalOldSalary);
        System.out.println("Total new salary = " + totalNewSalary);
        input.close();
    }
}
