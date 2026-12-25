import java.util.Scanner;

// Calculates simple interest from principal, rate, and time.
public class L2SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter rate of interest (percent per year): ");
        double rate = input.nextDouble();

        System.out.print("Enter time in years: ");
        double time = input.nextDouble();

        double percentageBase = 100.0;
        double simpleInterest = (principal * rate * time) / percentageBase;

        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                "% and Time " + time + " years.");

        input.close();
    }
}
