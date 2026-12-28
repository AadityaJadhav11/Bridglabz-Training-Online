import java.util.Scanner;

/**
 * Level 1 - Program 9: TwoDimensionalToOneDimensional
 * Complete solution following the lab PDF instructions.
 */
class L1_09_TwoDimensionalToOneDimensional {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate matrix dimensions.
        if (rows <= 0 || columns <= 0) {
            System.out.println("Rows and columns must be positive.");
            input.close();
            return;
        }

        int[][] matrix = new int[rows][columns];
        int[] array = new int[rows * columns];

        // Read the matrix elements.
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.print("Enter element [" + row + "][" + column + "]: ");
                matrix[row][column] = input.nextInt();
            }
        }

        // Copy matrix elements into the one-dimensional array in row-major order.
        int index = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                array[index] = matrix[row][column];
                index++;
            }
        }

        // Display the one-dimensional array.
        System.out.print("One-dimensional array: ");
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
        input.close();
    }
}
