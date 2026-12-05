class Solution {
    private static final int OFFSET = 150; // differences range from -150 to 150
    private char[] digits;
    private long[][][] memo;

    public long countBalanced(long low, long high) {
        return count(high) - count(low - 1);
    }

    /** Balanced numbers from 1 to x. */
    private long count(long x) {
        if (x < 10) {
            return 0; // one digit is never enough
        }
        digits = Long.toString(x).toCharArray();
        memo = new long[digits.length][2 * OFFSET + 1][2];
        for (long[][] a : memo) {
            for (long[] b : a) {
                Arrays.fill(b, -1);
            }
        }
        return go(0, 0, 0, true, false);
    }

    /** pos: next place; diff: odd-position sum minus even-position sum; parity: 0 if the next digit is at an odd position. */
    private long go(int pos, int diff, int parity, boolean tight, boolean started) {
        if (pos == digits.length) {
            return started && diff == 0 ? 1 : 0;
        }
        if (!tight && started && memo[pos][diff + OFFSET][parity] != -1) {
            return memo[pos][diff + OFFSET][parity];
        }
        int limit = tight ? digits[pos] - '0' : 9;
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            boolean nowTight = tight && d == limit;
            if (!started && d == 0) {
                total += go(pos + 1, 0, 0, nowTight, false); // still a leading zero
            } else {
                int nd = parity == 0 ? diff + d : diff - d; // the first digit is at an odd position
                total += go(pos + 1, nd, 1 - parity, nowTight, true);
            }
        }
        if (!tight && started) {
            memo[pos][diff + OFFSET][parity] = total;
        }
        return total;
    }
}
