class Solution {
    private char[] digits;
    private int[][] memo;

    public int numDupDigitsAtMostN(int n) {
        digits = Integer.toString(n).toCharArray();
        memo = new int[digits.length][1 << 10];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return n - (count(0, 0, true, false) - 1); // the count includes 0 (nothing placed): remove it
    }

    /** Numbers (including 0) completing the prefix, with all digits distinct. */
    private int count(int pos, int mask, boolean tight, boolean started) {
        if (pos == digits.length) {
            return 1;
        }
        if (!tight && started && memo[pos][mask] >= 0) {
            return memo[pos][mask];
        }
        int limit = tight ? digits[pos] - '0' : 9;
        int total = 0;
        for (int d = 0; d <= limit; d++) {
            boolean nextTight = tight && d == limit;
            if (!started && d == 0) {
                total += count(pos + 1, mask, nextTight, false); // still only leading zeros
            } else if ((mask >> d & 1) == 0) {
                total += count(pos + 1, mask | 1 << d, nextTight, true);
            }
        }
        if (!tight && started) {
            memo[pos][mask] = total;
        }
        return total;
    }
}
