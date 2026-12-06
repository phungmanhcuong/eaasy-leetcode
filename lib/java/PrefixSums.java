/** Sum of any range nums[l..r] in O(1) after O(n) setup, and range adds with a difference array. */
final class PrefixSums {
    private final long[] pre;

    PrefixSums(int[] nums) {
        pre = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            pre[i + 1] = pre[i] + nums[i]; // pre[i] = sum of the first i numbers
        }
    }

    long rangeSum(int l, int r) { // inclusive
        return pre[r + 1] - pre[l];
    }

    /** Each update {l, r, v} adds v to positions l..r; returns the final array. */
    static long[] applyRangeAdds(int n, int[][] updates) {
        long[] diff = new long[n + 1];
        for (int[] u : updates) {
            diff[u[0]] += u[2];
            diff[u[1] + 1] -= u[2]; // stop adding after r
        }
        long[] out = new long[n];
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            out[i] = run;
        }
        return out;
    }
}
