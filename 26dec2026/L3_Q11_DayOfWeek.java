// Day of week (0 = Sunday). Run: java L3_Q11_DayOfWeek <month> <day> <year>

class L3_Q11_DayOfWeek {
    public static void main(String[] args) {
        // Month, day and year are required
        if (args.length < 3) {
            System.out.println("Usage: java L3_Q11_DayOfWeek <month> <day> <year>");
            return;
        }

        // Read the command line arguments
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Apply the Gregorian calendar formulas
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + 31 * m0 / 12) % 7;

        // Print the day number
        System.out.println(d0);
    }
}
