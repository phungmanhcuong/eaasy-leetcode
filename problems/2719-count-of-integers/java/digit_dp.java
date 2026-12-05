class Solution {
    private static final int MOD = 1_000_000_007;
    private String bound;
    private int lo;
    private int hi;
    private Integer[][] memo; // memo[pos][sum], only for positions no longer tied to the bound

    public int count(String num1, String num2, int min_sum, int max_sum) {
        lo = min_sum;
        hi = max_sum;
        long result = upTo(num2) - upTo(num1);
        int s = 0;
        for (char c : num1.toCharArray()) {
            s += c - '0';
        }
        if (s >= lo && s <= hi) {
            result++; // num1 itself was removed by the subtraction
        }
        return (int) ((result % MOD + MOD) % MOD);
    }

    /** Numbers from 0 to x whose digit sum is in [lo, hi]. */
    private long upTo(String x) {
        bound = x;
        memo = new Integer[x.length() + 1][hi + 1];
        return go(0, 0, true);
    }

    private int go(int pos, int sum, boolean tight) {
        if (sum > hi) {
            return 0;
        }
        if (pos == bound.length()) {
            return sum >= lo ? 1 : 0;
        }
        if (!tight && memo[pos][sum] != null) {
            return memo[pos][sum];
        }
        int limit = tight ? bound.charAt(pos) - '0' : 9; // while tied to the bound, digits cannot exceed it
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            total += go(pos + 1, sum + d, tight && d == limit);
        }
        int res = (int) (total % MOD);
        if (!tight) {
            memo[pos][sum] = res;
        }
        return res;
    }
}
