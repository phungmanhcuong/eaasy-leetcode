class Solution {
    private char[] bound;
    private int k;
    private Integer[][][] memo; // memo[pos][balance + 10][rem], for free, started states

    public int numberOfBeautifulIntegers(int low, int high, int k) {
        this.k = k;
        return upTo(high) - upTo(low - 1);
    }

    /** Beautiful numbers from 1 to x. */
    private int upTo(int x) {
        if (x <= 0) {
            return 0;
        }
        bound = String.valueOf(x).toCharArray();
        memo = new Integer[bound.length][21][k];
        return go(0, 0, 0, true, false);
    }

    private int go(int pos, int balance, int rem, boolean tight, boolean started) {
        if (pos == bound.length) {
            return started && balance == 0 && rem == 0 ? 1 : 0;
        }
        if (!tight && started && memo[pos][balance + 10][rem] != null) {
            return memo[pos][balance + 10][rem];
        }
        int limit = tight ? bound[pos] - '0' : 9;
        int total = 0;
        for (int d = 0; d <= limit; d++) {
            boolean nowTight = tight && d == limit;
            if (!started && d == 0) {
                total += go(pos + 1, 0, 0, nowTight, false); // still a leading zero
            } else {
                int b = balance + (d % 2 == 0 ? 1 : -1); // +1 for an even digit, -1 for an odd one
                total += go(pos + 1, b, (rem * 10 + d) % k, nowTight, true);
            }
        }
        if (!tight && started) {
            memo[pos][balance + 10][rem] = total;
        }
        return total;
    }
}
