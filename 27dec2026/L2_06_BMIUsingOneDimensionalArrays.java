import java.util.Scanner;

/**
 * Level 2 - Program 6: BMIUsingOneDimensionalArrays
 * Complete solution following the lab PDF instructions.
 */
class L2_06_BMIUsingOneDimensionalArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int personCount = input.nextInt();

        // Validate the number of persons.
        if (personCount <= 0) {
            System.out.println("Number of persons must be positive.");
            input.close();
            return;
        }

        double[] weights = new double[personCount];
        double[] heights = new double[personCount];
        double[] bmiValues = new double[personCount];
        String[] weightStatus = new String[personCount];

        // Read positive weight and height values.
        for (int index = 0; index < personCount; index++) {
            System.out.println("Person " + (index + 1));
            System.out.print("Weight in kg: ");
            weights[index] = input.nextDouble();
            System.out.print("Height in cm: ");
            heights[index] = input.nextDouble();

            while (weights[index] <= 0.0 || heights[index] <= 0.0) {
                System.out.println("Weight and height must be positive. Enter again.");
                System.out.print("Weight in kg: ");
                weights[index] = input.nextDouble();
                System.out.print("Height in cm: ");
                heights[index] = input.nextDouble();
            }
        }

        // Calculate BMI and assign the category from the PDF table.
        for (int index = 0; index < personCount; index++) {
            double heightInMetres = heights[index] / 100.0;
            bmiValues[index] = weights[index] / (heightInMetres * heightInMetres);

            if (bmiValues[index] <= 18.4) {
                weightStatus[index] = "Underweight";
            } else if (bmiValues[index] <= 24.9) {
                weightStatus[index] = "Normal";
            } else if (bmiValues[index] <= 39.9) {
                weightStatus[index] = "Overweight";
            } else {
                weightStatus[index] = "Obese";
            }
        }

        // Display the recorded measurements and computed results.
        for (int index = 0; index < personCount; index++) {
            System.out.println("Person " + (index + 1)
                    + ": Height = " + heights[index] + " cm"
                    + ", Weight = " + weights[index] + " kg"
                    + ", BMI = " + bmiValues[index]
                    + ", Status = " + weightStatus[index]);
        }
        input.close();
    }
}
