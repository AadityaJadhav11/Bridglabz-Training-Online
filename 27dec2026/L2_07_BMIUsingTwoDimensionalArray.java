import java.util.Scanner;

/**
 * Level 2 - Program 7: BMIUsingTwoDimensionalArray
 * Complete solution following the lab PDF instructions.
 */
class L2_07_BMIUsingTwoDimensionalArray {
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

        double[][] personData = new double[personCount][3];
        String[] weightStatus = new String[personCount];

        // Store weight, height, and BMI in columns 0, 1, and 2 respectively.
        for (int index = 0; index < personCount; index++) {
            System.out.println("Person " + (index + 1));
            System.out.print("Weight in kg: ");
            personData[index][0] = input.nextDouble();
            System.out.print("Height in cm: ");
            personData[index][1] = input.nextDouble();

            while (personData[index][0] <= 0.0 || personData[index][1] <= 0.0) {
                System.out.println("Weight and height must be positive. Enter again.");
                System.out.print("Weight in kg: ");
                personData[index][0] = input.nextDouble();
                System.out.print("Height in cm: ");
                personData[index][1] = input.nextDouble();
            }
        }

        // Calculate BMI and determine the status for each person.
        for (int index = 0; index < personCount; index++) {
            double heightInMetres = personData[index][1] / 100.0;
            personData[index][2] = personData[index][0] / (heightInMetres * heightInMetres);

            if (personData[index][2] <= 18.4) {
                weightStatus[index] = "Underweight";
            } else if (personData[index][2] <= 24.9) {
                weightStatus[index] = "Normal";
            } else if (personData[index][2] <= 39.9) {
                weightStatus[index] = "Overweight";
            } else {
                weightStatus[index] = "Obese";
            }
        }

        // Display height, weight, BMI, and status.
        for (int index = 0; index < personCount; index++) {
            System.out.println("Person " + (index + 1)
                    + ": Height = " + personData[index][1] + " cm"
                    + ", Weight = " + personData[index][0] + " kg"
                    + ", BMI = " + personData[index][2]
                    + ", Status = " + weightStatus[index]);
        }
        input.close();
    }
}
