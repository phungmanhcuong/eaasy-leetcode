class Solution {
    private int[] digits;
    private long[][] memo;
    private int k;

    public long goodIntegers(long l, long r, int k) {
        this.k = k;
        return upTo(r) - upTo(l - 1);
    }

    /** Good numbers from 1 to x. */
    private long upTo(long x) {
        if (x <= 0) {
            return 0;
        }
        String s = Long.toString(x);
        digits = new int[s.length()];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = s.charAt(i) - '0';
        }
        memo = new long[digits.length][11];
        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }
        return go(0, 10, true) - 1; // drop the number 0 (all leading zeros)
    }

    /** prev: the previous digit, or 10 if the number has not started. */
    private long go(int pos, int prev, boolean tight) {
        if (pos == digits.length) {
            return 1;
        }
        if (!tight && memo[pos][prev] != -1) {
            return memo[pos][prev];
        }
        int limit = tight ? digits[pos] : 9;
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            boolean nowTight = tight && d == limit;
            if (prev == 10) {
                total += go(pos + 1, d == 0 ? 10 : d, nowTight); // still a leading zero, or the first digit
            } else if (Math.abs(d - prev) <= k) {
                total += go(pos + 1, d, nowTight);
            }
        }
        if (!tight) {
            memo[pos][prev] = total;
        }
        return total;
    }
}
