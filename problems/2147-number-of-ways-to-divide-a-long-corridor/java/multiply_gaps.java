class Solution {
    public int numberOfWays(String corridor) {
        final long mod = 1_000_000_007;
        long ways = 1;
        int seats = 0;
        int lastSeat = -1; // index of the most recent seat
        for (int i = 0; i < corridor.length(); i++) {
            if (corridor.charAt(i) != 'S') {
                continue;
            }
            seats++;
            if (seats >= 3 && seats % 2 == 1) { // the first seat of a new section
                ways = ways * (i - lastSeat) % mod; // the divider fits in any gap since the last seat
            }
            lastSeat = i;
        }
        return seats > 0 && seats % 2 == 0 ? (int) ways : 0;
    }
}
