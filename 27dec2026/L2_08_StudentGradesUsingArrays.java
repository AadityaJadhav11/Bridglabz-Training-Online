import java.util.Scanner;

/**
 * Level 2 - Program 8: StudentGradesUsingArrays
 * Complete solution following the lab PDF instructions.
 */
class L2_08_StudentGradesUsingArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int studentCount = input.nextInt();

        // Validate the number of students.
        if (studentCount <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        double[] physics = new double[studentCount];
        double[] chemistry = new double[studentCount];
        double[] maths = new double[studentCount];
        double[] percentages = new double[studentCount];
        String[] grades = new String[studentCount];

        // Read marks and re-enter the complete set if any mark is negative or above 100.
        for (int index = 0; index < studentCount; index++) {
            System.out.println("Student " + (index + 1));
            System.out.print("Physics marks: ");
            physics[index] = input.nextDouble();
            System.out.print("Chemistry marks: ");
            chemistry[index] = input.nextDouble();
            System.out.print("Maths marks: ");
            maths[index] = input.nextDouble();

            while (physics[index] < 0 || physics[index] > 100
                    || chemistry[index] < 0 || chemistry[index] > 100
                    || maths[index] < 0 || maths[index] > 100) {
                System.out.println("Marks must be between 0 and 100. Enter all three marks again.");
                System.out.print("Physics marks: ");
                physics[index] = input.nextDouble();
                System.out.print("Chemistry marks: ");
                chemistry[index] = input.nextDouble();
                System.out.print("Maths marks: ");
                maths[index] = input.nextDouble();
            }
        }

        // Calculate percentage and grade using the PDF grading table.
        for (int index = 0; index < studentCount; index++) {
            percentages[index] = (physics[index] + chemistry[index] + maths[index]) / 3.0;

            if (percentages[index] >= 80.0) {
                grades[index] = "A";
            } else if (percentages[index] >= 70.0) {
                grades[index] = "B";
            } else if (percentages[index] >= 60.0) {
                grades[index] = "C";
            } else if (percentages[index] >= 50.0) {
                grades[index] = "D";
            } else if (percentages[index] >= 40.0) {
                grades[index] = "E";
            } else {
                grades[index] = "R";
            }
        }

        // Display student marks, percentage, and grade.
        for (int index = 0; index < studentCount; index++) {
            System.out.println("Student " + (index + 1)
                    + ": Physics = " + physics[index]
                    + ", Chemistry = " + chemistry[index]
                    + ", Maths = " + maths[index]
                    + ", Percentage = " + percentages[index]
                    + ", Grade = " + grades[index]);
        }
        input.close();
    }
}
