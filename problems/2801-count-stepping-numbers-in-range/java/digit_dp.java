class Solution {
    private static final int MOD = 1_000_000_007;
    private String bound;
    private Integer[][] memo; // memo[pos][last], for states that are free (below the bound) and started

    public int countSteppingNumbers(String low, String high) {
        long result = upTo(high) - upTo(low) + (stepping(low) ? 1 : 0); // low itself was subtracted
        return (int) ((result % MOD + MOD) % MOD);
    }

    private boolean stepping(String s) {
        for (int i = 1; i < s.length(); i++) {
            if (Math.abs(s.charAt(i) - s.charAt(i - 1)) != 1) {
                return false;
            }
        }
        return true;
    }

    /** Stepping numbers from 1 to x. */
    private long upTo(String x) {
        bound = x;
        memo = new Integer[x.length()][10];
        return go(0, 0, true, false);
    }

    private int go(int pos, int last, boolean tight, boolean started) {
        if (pos == bound.length()) {
            return started ? 1 : 0;
        }
        if (!tight && started && memo[pos][last] != null) {
            return memo[pos][last];
        }
        int limit = tight ? bound.charAt(pos) - '0' : 9; // while equal to the bound, digits cannot go above it
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            boolean nowTight = tight && d == limit;
            if (!started) {
                total += go(pos + 1, d, nowTight, d != 0); // leading zeros: the number has not started yet
            } else if (Math.abs(d - last) == 1) {
                total += go(pos + 1, d, nowTight, true); // neighbours must differ by exactly 1
            }
        }
        int res = (int) (total % MOD);
        if (!tight && started) {
            memo[pos][last] = res;
        }
        return res;
    }
}
