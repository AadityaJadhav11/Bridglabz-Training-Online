// Find the youngest and tallest of three friends
import java.util.Scanner;

class L2_Q06_YoungestAndTallest {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read ageAmar from the user
        System.out.print("Enter age of Amar: ");
        int ageAmar = input.nextInt();
        // Read heightAmar from the user
        System.out.print("Enter height of Amar: ");
        double heightAmar = input.nextDouble();
        // Read ageAkbar from the user
        System.out.print("Enter age of Akbar: ");
        int ageAkbar = input.nextInt();
        // Read heightAkbar from the user
        System.out.print("Enter height of Akbar: ");
        double heightAkbar = input.nextDouble();
        // Read ageAnthony from the user
        System.out.print("Enter age of Anthony: ");
        int ageAnthony = input.nextInt();
        // Read heightAnthony from the user
        System.out.print("Enter height of Anthony: ");
        double heightAnthony = input.nextDouble();

        // Find the smallest age and the largest height
        int youngestAge = Math.min(ageAmar, Math.min(ageAkbar, ageAnthony));
        double tallestHeight = Math.max(heightAmar, Math.max(heightAkbar, heightAnthony));

        // Display the youngest (ties are all shown)
        if (ageAmar == youngestAge) {
            System.out.println("Youngest friend: Amar");
        }
        if (ageAkbar == youngestAge) {
            System.out.println("Youngest friend: Akbar");
        }
        if (ageAnthony == youngestAge) {
            System.out.println("Youngest friend: Anthony");
        }

        // Display the tallest (ties are all shown)
        if (heightAmar == tallestHeight) {
            System.out.println("Tallest friend: Amar");
        }
        if (heightAkbar == tallestHeight) {
            System.out.println("Tallest friend: Akbar");
        }
        if (heightAnthony == tallestHeight) {
            System.out.println("Tallest friend: Anthony");
        }

        // Close the Scanner
        input.close();
    }
}
