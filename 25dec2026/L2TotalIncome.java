import java.util.Scanner;

// Calculates total income by adding salary and bonus.
public class L2TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary in INR: ");
        double salary = input.nextDouble();

        System.out.print("Enter bonus in INR: ");
        double bonus = input.nextDouble();

        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary +
                " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}
