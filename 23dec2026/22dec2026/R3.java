import java.util.Arrays;

public class R3 {
    public static void main(String[] args) {

        int[] numbers = {0, 14, 0, 28, 9, 0, 35};

        int index = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] != 0) {
                numbers[index] = numbers[i];
                index++;
            }
        }

        while (index < numbers.length) {
            numbers[index] = 0;
            index++;
        }

        System.out.println("Compacted Row: " + Arrays.toString(numbers));
    }
}