// BMI and weight status
import java.util.Scanner;

class L3_Q07_BmiCalculator {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read weight from the user
        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();
        // Read heightCm from the user
        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        // Validate the input
        if (weight > 0 && heightCm > 0) {
            // Convert cm to meters and compute BMI
            double heightM = heightCm / 100;
            double bmi = weight / (heightM * heightM);

            // Decide the weight status
            String status;
            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 25.0) {
                status = "Normal";
            } else if (bmi < 40.0) {
                status = "Overweight";
            } else {
                status = "Obese";
            }
            System.out.printf("BMI: %.2f%n", bmi);
            System.out.println("Status: " + status);
        } else {
            System.out.println("Weight and height must be positive");
        }

        // Close the Scanner
        input.close();
    }
}
