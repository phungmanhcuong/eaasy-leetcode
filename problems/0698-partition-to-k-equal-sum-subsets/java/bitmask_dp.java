class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        if (total % k != 0) {
            return false;
        }
        int target = total / k;
        int n = nums.length;
        // fill[mask]: amount in the bucket currently being filled when exactly the numbers in mask are used
        // (completed buckets are emptied: the sum modulo target); -1 if the subset cannot be arranged
        int[] fill = new int[1 << n];
        Arrays.fill(fill, -1);
        fill[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (fill[mask] < 0) {
                continue;
            }
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 0 && fill[mask] + nums[i] <= target) {
                    fill[mask | 1 << i] = (fill[mask] + nums[i]) % target;
                }
            }
        }
        return fill[(1 << n) - 1] == 0;
    }
}
