// Program 5: Divide pens equally among students
public class L1PenDistribution {
    public static void main(String[] args) {
        // Store the total pens and number of students.
        int totalPens = 14;
        int numberOfStudents = 3;

        // Use division for equal distribution and modulus for the remainder.
        int pensPerStudent = totalPens / numberOfStudents;
        int remainingPens = totalPens % numberOfStudents;

        System.out.println("The Pen Per Student is " + pensPerStudent
                + " and the remaining pen not distributed is " + remainingPens);
    }
}
