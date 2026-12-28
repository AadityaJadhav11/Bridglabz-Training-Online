import java.util.Scanner;

/**
 * Level 2 - Program 9: StudentGradesUsingTwoDimensionalArray
 * Complete solution following the lab PDF instructions.
 */
class L2_09_StudentGradesUsingTwoDimensionalArray {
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

        double[][] marks = new double[studentCount][3];
        double[] percentages = new double[studentCount];
        String[] grades = new String[studentCount];
        String[] subjects = {"Physics", "Chemistry", "Maths"};

        // Read marks in the 2D array and validate each subject mark.
        for (int index = 0; index < studentCount; index++) {
            System.out.println("Student " + (index + 1));
            for (int subject = 0; subject < marks[index].length; subject++) {
                System.out.print(subjects[subject] + " marks: ");
                marks[index][subject] = input.nextDouble();
                while (marks[index][subject] < 0.0 || marks[index][subject] > 100.0) {
                    System.out.print("Invalid marks. Enter a value from 0 to 100: ");
                    marks[index][subject] = input.nextDouble();
                }
            }
        }

        // Calculate percentage and assign grade using the PDF table.
        for (int index = 0; index < studentCount; index++) {
            double totalMarks = 0.0;
            for (int subject = 0; subject < marks[index].length; subject++) {
                totalMarks += marks[index][subject];
            }
            percentages[index] = totalMarks / marks[index].length;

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

        // Display all marks, percentage, and grade.
        for (int index = 0; index < studentCount; index++) {
            System.out.println("Student " + (index + 1)
                    + ": Physics = " + marks[index][0]
                    + ", Chemistry = " + marks[index][1]
                    + ", Maths = " + marks[index][2]
                    + ", Percentage = " + percentages[index]
                    + ", Grade = " + grades[index]);
        }
        input.close();
    }
}
