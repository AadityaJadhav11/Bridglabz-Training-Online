// Program 16: Calculate maximum possible handshakes among students
import java.util.Scanner;

public class L1HandshakeCalculation {
    public static void main(String[] args) {
        // Create a Scanner object to read keyboard input.
        Scanner input = new Scanner(System.in);

        // Store the formula divisor and read the number of students.
        int numberOfPairsDivisor = 2;
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Calculate the maximum number of unique handshakes.
        int totalHandshakes =
                (numberOfStudents * (numberOfStudents - 1)) / numberOfPairsDivisor;

        System.out.println("The maximum number of possible handshakes is "
                + totalHandshakes);

        input.close();
    }
}
