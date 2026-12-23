public class R1 {
    public static void main(String[] args) {

        int[] numbers = {153, 240, 370};

        for (int i = 0; i < numbers.length; i++) {

            int number = numbers[i];
            int temp = number;
            int sum = 0;

            while (temp > 0) {

                int digit = temp % 10;

                sum = sum + (digit * digit * digit);

                temp = temp / 10;
            }

            if (sum == number) {
                System.out.println(number + " -> Special Match");
            } else {
                System.out.println(number + " -> Regular");
            }
        }
    }
}