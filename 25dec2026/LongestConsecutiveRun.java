
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveRun {
    public static void main(String[] args) {

        int[] numbers = {100, 4, 200, 1, 3, 2};

        Set<Integer> set = new HashSet<>();

        for (int number : numbers) {
            set.add(number);
        }

        int longestRun = 0;

        for (int number : set) {

            if (!set.contains(number - 1)) {

                int currentNumber = number;
                int currentRun = 1;

                while (set.contains(currentNumber + 1)) {
                    currentNumber++;
                    currentRun++;
                }

                if (currentRun > longestRun) {
                    longestRun = currentRun;
                }
            }
        }

        System.out.println(
            "Longest Consecutive Run Length: " + longestRun
        );
    }
}
