class Solution {
    public int daysBetweenDates(String date1, String date2) {
        return Math.abs(days(date1) - days(date2));
    }

    /** Days from 1 January 1971 to the date. */
    private int days(String date) {
        int y = Integer.parseInt(date.substring(0, 4));
        int m = Integer.parseInt(date.substring(5, 7));
        int d = Integer.parseInt(date.substring(8, 10));
        int[] monthDays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int total = d - 1;
        for (int year = 1971; year < y; year++) {
            total += isLeap(year) ? 366 : 365;
        }
        for (int month = 1; month < m; month++) {
            total += monthDays[month - 1] + (month == 2 && isLeap(y) ? 1 : 0);
        }
        return total;
    }

    private boolean isLeap(int y) {
        return y % 4 == 0 && (y % 100 != 0 || y % 400 == 0);
    }
}
