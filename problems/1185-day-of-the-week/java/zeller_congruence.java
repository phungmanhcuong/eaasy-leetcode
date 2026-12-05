class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] names = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        if (month < 3) { // January and February count as months 13 and 14 of the previous year
            month += 12;
            year--;
        }
        int k = year % 100; // year within the century
        int j = year / 100; // century
        int h = (day + 13 * (month + 1) / 5 + k + k / 4 + j / 4 + 5 * j) % 7; // 0 = Saturday
        return names[h];
    }
}
