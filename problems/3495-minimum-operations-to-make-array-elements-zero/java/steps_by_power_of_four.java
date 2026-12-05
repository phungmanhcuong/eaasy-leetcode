class Solution {
    public long minOperations(int[][] queries) {
        long total = 0;
        for (int[] q : queries) {
            long steps = stepsUpTo(q[1]) - stepsUpTo(q[0] - 1);
            total += (steps + 1) / 2; // each operation does two steps
        }
        return total;
    }

    /** Total steps for all numbers 1 .. x: numbers in [4^(d-1), 4^d - 1] need d steps. */
    private long stepsUpTo(long x) {
        long sum = 0;
        long low = 1;
        for (int d = 1; low <= x; d++) {
            long high = Math.min(x, low * 4 - 1);
            sum += (high - low + 1) * d;
            low *= 4;
        }
        return sum;
    }
}
