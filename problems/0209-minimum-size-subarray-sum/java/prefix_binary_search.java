class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1]; // prefix[i]: sum of the first i values; rising, since values are positive
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        int best = Integer.MAX_VALUE;
        for (int start = 0; start < n; start++) {
            long need = prefix[start] + target; // the window start..end-1 works when prefix[end] >= need
            int lo = start + 1;
            int hi = n + 1;
            while (lo < hi) { // first end with prefix[end] >= need
                int mid = (lo + hi) >>> 1;
                if (prefix[mid] < need) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (lo <= n) {
                best = Math.min(best, lo - start);
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}
