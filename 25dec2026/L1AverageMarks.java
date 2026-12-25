// Program 2: Calculate Sam's average percentage in PCM
public class L1AverageMarks {
    public static void main(String[] args) {
        // Store the marks and calculation values in variables.
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int numberOfSubjects = 3;
        double maximumMarksPerSubject = 100.0;

        // Calculate the average marks and average percentage.
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averageMarks = (double) totalMarks / numberOfSubjects;
        double averagePercentage =
                (averageMarks / maximumMarksPerSubject) * 100.0;

        System.out.println("Sam's average mark in PCM is " + averagePercentage);
    }
}
