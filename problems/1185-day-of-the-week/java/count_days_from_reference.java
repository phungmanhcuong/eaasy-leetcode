class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] names = {"Friday", "Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday"};
        int[] monthDays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int days = 0; // days elapsed since 1 January 1971, which was a Friday
        for (int y = 1971; y < year; y++) {
            days += isLeap(y) ? 366 : 365;
        }
        for (int m = 1; m < month; m++) {
            days += monthDays[m - 1];
            if (m == 2 && isLeap(year)) {
                days++;
            }
        }
        days += day - 1;
        return names[days % 7];
    }

    private boolean isLeap(int y) {
        return y % 4 == 0 && (y % 100 != 0 || y % 400 == 0);
    }
}
