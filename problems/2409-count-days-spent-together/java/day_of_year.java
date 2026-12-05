class Solution {
    private static final int[] DAYS = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int start = Math.max(day(arriveAlice), day(arriveBob)); // both are there from the later arrival
        int end = Math.min(day(leaveAlice), day(leaveBob)); // until the earlier departure
        return Math.max(0, end - start + 1);
    }

    private int day(String date) {
        int month = Integer.parseInt(date.substring(0, 2));
        int d = Integer.parseInt(date.substring(3));
        for (int m = 0; m < month - 1; m++) {
            d += DAYS[m];
        }
        return d;
    }
}
