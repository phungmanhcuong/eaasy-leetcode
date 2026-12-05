class Solution {
    public int waysToSplit(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        int total = prefix[n];
        long ways = 0;
        for (int i = 1; i <= n - 2; i++) { // left part = nums[0..i-1], sum prefix[i]
            int left = prefix[i];
            if (3L * left > total) {
                break; // the left part is already too big
            }
            // the middle ends at j (exclusive), i < j < n:
            // middle = prefix[j] - left >= left           -> prefix[j] >= 2 * left
            // right  = total - prefix[j] >= prefix[j] - left -> prefix[j] <= (total + left) / 2
            int lo = firstAtLeast(prefix, Math.max(i + 1, 0), n, 2 * left);
            int hi = firstAtLeast(prefix, Math.max(i + 1, 0), n, (total + left) / 2 + 1);
            if (hi > lo) {
                ways += hi - lo;
            }
        }
        return (int) (ways % 1_000_000_007);
    }

    /** The first index j in [from, to) with prefix[j] >= value (prefix is non-decreasing). */
    private int firstAtLeast(int[] prefix, int from, int to, int value) {
        int lo = from;
        int hi = to;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (prefix[mid] >= value) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
