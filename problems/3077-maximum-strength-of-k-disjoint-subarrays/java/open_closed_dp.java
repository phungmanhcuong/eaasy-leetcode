class Solution {
    public long maximumStrength(int[] nums, int k) {
        long none = Long.MIN_VALUE / 4;
        long[] open = new long[k + 1]; // best total with subarray j still open
        long[] done = new long[k + 1]; // best total with j subarrays finished
        Arrays.fill(open, none);
        Arrays.fill(done, none);
        done[0] = 0;
        for (int x : nums) {
            for (int j = k; j >= 1; j--) { // high j first, so done[j - 1] is still from before x
                long weight = (long) (k - j + 1) * (j % 2 == 1 ? 1 : -1);
                long best = Math.max(open[j], done[j - 1]); // keep going, or start subarray j here
                if (best > none) {
                    open[j] = best + weight * x;
                    done[j] = Math.max(done[j], open[j]); // subarray j may end at x
                }
            }
        }
        return done[k];
    }
}
