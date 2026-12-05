class Solution {
    private char[] digits;
    private Long[][] memo; // memo[pos][ones]: only for the "not tight" state

    public int countDigitOne(int n) {
        digits = Integer.toString(n).toCharArray();
        memo = new Long[digits.length][digits.length + 1];
        return (int) count(0, 0, true);
    }

    /**
     * Total number of 1 digits over all ways to fill the positions from `pos` on, given `ones` ones so far.
     * tight: the digits chosen so far equal the prefix of n, so the next digit is limited by n's digit.
     */
    private long count(int pos, int ones, boolean tight) {
        if (pos == digits.length) {
            return ones;
        }
        if (!tight && memo[pos][ones] != null) {
            return memo[pos][ones];
        }
        int limit = tight ? digits[pos] - '0' : 9;
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            total += count(pos + 1, ones + (d == 1 ? 1 : 0), tight && d == limit);
        }
        if (!tight) {
            memo[pos][ones] = total;
        }
        return total;
    }
}
