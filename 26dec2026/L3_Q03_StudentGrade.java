// Percentage, grade and remarks for three subjects
import java.util.Scanner;

class L3_Q03_StudentGrade {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read physics from the user
        System.out.print("Enter Physics marks (out of 100): ");
        double physics = input.nextDouble();
        // Read chemistry from the user
        System.out.print("Enter Chemistry marks (out of 100): ");
        double chemistry = input.nextDouble();
        // Read maths from the user
        System.out.print("Enter Maths marks (out of 100): ");
        double maths = input.nextDouble();

        // Compute the total, average and percentage
        int subjectCount = 3;
        double maximumPerSubject = 100.0;
        double total = physics + chemistry + maths;
        double average = total / subjectCount;
        double percentage = total * 100 / (subjectCount * maximumPerSubject);

        // Decide the grade and remarks
        String grade;
        String remarks;
        if (percentage >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (percentage >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (percentage >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (percentage >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (percentage >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        // Display the results
        System.out.printf("Average Mark: %.2f%n", average);
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        // Close the Scanner
        input.close();
    }
}
