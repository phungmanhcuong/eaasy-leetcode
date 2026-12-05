class Solution {
    private static final int V = 100_001;

    public long maxAlternatingSum(int[] nums, int k) {
        int n = nums.length;
        long[] up = new long[n]; // best sum ending at i, last step went up (or i alone)
        long[] down = new long[n]; // best sum ending at i, last step went down (or i alone)
        long[] lowTree = new long[V + 1]; // max down[j] by value, asked for values below x
        long[] highTree = new long[V + 1]; // max up[j] by reversed value, asked for values above x
        long best = 0;
        for (int i = 0; i < n; i++) {
            int j = i - k;
            if (j >= 0) { // j is now far enough back to come before i
                update(lowTree, nums[j], down[j]);
                update(highTree, V - nums[j], up[j]);
            }
            int x = nums[i];
            up[i] = x + query(lowTree, x - 1); // after a smaller number that ended with a step down
            down[i] = x + query(highTree, V - x - 1); // after a larger number that ended with a step up
            best = Math.max(best, Math.max(up[i], down[i]));
        }
        return best;
    }

    private void update(long[] t, int i, long v) {
        for (; i <= V; i += i & -i) {
            t[i] = Math.max(t[i], v);
        }
    }

    private long query(long[] t, int i) { // max over positions 1 .. i (0 if none)
        long r = 0;
        for (; i > 0; i -= i & -i) {
            r = Math.max(r, t[i]);
        }
        return r;
    }
}
