// Spring Season check (March 20 to June 20). Run: java L1_Q07_SpringSeason <month> <day>

class L1_Q07_SpringSeason {
    public static void main(String[] args) {
        // Both month and day are required
        if (args.length < 2) {
            System.out.println("Usage: java L1_Q07_SpringSeason <month> <day>");
            return;
        }

        // Read month and day from the command line
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check each part of the spring season
        boolean isSpring = (month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= 20);

        // Print the result
        System.out.println(isSpring ? "Its a Spring Season" : "Not a Spring Season");
    }
}
