class Solution {
    public int minOperations(int[] nums, int x) {
        long target = -x; // the middle block must sum to total - x
        for (int v : nums) {
            target += v;
        }
        if (target < 0) {
            return -1;
        }
        int n = nums.length;
        int best = -1; // longest middle block with that sum
        long sum = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            sum += nums[right];
            while (sum > target) { // positive numbers: shrinking always lowers the sum
                sum -= nums[left++];
            }
            if (sum == target) {
                best = Math.max(best, right - left + 1);
            }
        }
        return best == -1 ? -1 : n - best; // everything outside the middle block is removed
    }
}
