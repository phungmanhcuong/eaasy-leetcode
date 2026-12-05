class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] seats = new int[n + 1]; // first the changes between consecutive flights, then the totals
        for (int[] b : bookings) {
            seats[b[0] - 1] += b[2]; // from flight first (1-indexed) on
            seats[b[1]] -= b[2]; // no longer after flight last
        }
        for (int i = 1; i < n; i++) {
            seats[i] += seats[i - 1];
        }
        return Arrays.copyOf(seats, n);
    }
}
