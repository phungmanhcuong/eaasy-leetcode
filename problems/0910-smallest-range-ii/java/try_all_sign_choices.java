class Solution {
    public int smallestRangeII(int[] nums, int k) {
        int n = nums.length;
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << n); mask++) { // bit i set: nums[i] goes up, otherwise down
            int high = Integer.MIN_VALUE;
            int low = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int v = nums[i] + ((mask >> i & 1) == 1 ? k : -k);
                high = Math.max(high, v);
                low = Math.min(low, v);
            }
            best = Math.min(best, high - low);
        }
        return best;
    }
}
