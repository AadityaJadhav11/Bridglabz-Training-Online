import java.util.Arrays;

public class R5 {
    public static void main(String[] args) {

        int[] shelf = {10, 20, 30, 40, 50, 60};

        int k = 2;

        k = k % shelf.length;

        int[] result = new int[shelf.length];

        for (int i = 0; i < shelf.length; i++) {
            result[i] = shelf[(i + k) % shelf.length];
        }

        System.out.println("Updated Shelf: " + Arrays.toString(result));
    }
}