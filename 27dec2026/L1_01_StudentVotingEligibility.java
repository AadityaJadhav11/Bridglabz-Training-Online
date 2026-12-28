import java.util.Scanner;

/**
 * Level 1 - Program 1: StudentVotingEligibility
 * Complete solution following the lab PDF instructions.
 */
class L1_01_StudentVotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int studentCount = 10;
        int votingAge = 18;
        int[] ages = new int[studentCount];

        // Read the age of each student.
        for (int index = 0; index < ages.length; index++) {
            System.out.print("Enter age of student " + (index + 1) + ": ");
            ages[index] = input.nextInt();
        }

        // Check voting eligibility for every student.
        for (int index = 0; index < ages.length; index++) {
            int age = ages[index];
            if (age < 0) {
                System.out.println("Invalid age for student " + (index + 1));
            } else if (age >= votingAge) {
                System.out.println("The student with the age " + age + " can vote.");
            } else {
                System.out.println("The student with the age " + age + " cannot vote.");
            }
        }
        input.close();
    }
}
