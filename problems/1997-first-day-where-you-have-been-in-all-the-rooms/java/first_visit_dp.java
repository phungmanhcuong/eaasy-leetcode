class Solution {
    public int firstDayBeenInAllRooms(int[] nextVisit) {
        final long mod = 1_000_000_007;
        int n = nextVisit.length;
        long[] day = new long[n]; // day[i]: the first day you stand in room i
        for (int i = 0; i + 1 < n; i++) {
            // first visit to i (odd count) sends you back to nextVisit[i]; walking back up to i takes
            // day[i] - day[nextVisit[i]] days; the second visit (even count) moves you to i + 1
            day[i + 1] = ((2 * day[i] - day[nextVisit[i]] + 2) % mod + mod) % mod;
        }
        return (int) day[n - 1];
    }
}
