public class P4 {
    public static void main(String[] args) {

        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        boolean[] visited = new boolean[tags.length];

        for (int i = 0; i < tags.length; i++) {

            if (visited[i]) {
                continue;
            }

            int count = 0;

            for (int j = 0; j < tags.length; j++) {

                if (tags[i] == tags[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(tags[i] + " -> " + count + " player(s)");
        }
    }
}