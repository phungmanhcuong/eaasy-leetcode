class Solution {
    public int maximumTop(int[] nums, int k) {
        int n = nums.length;
        if (n == 1) {
            return k % 2 == 1 ? -1 : nums[0]; // remove and put back; an odd count leaves the pile empty
        }
        int best = -1;
        for (int i = 0; i < Math.min(n, k - 1); i++) {
            best = Math.max(best, nums[i]); // remove k - 1 numbers, then put the best of them back
        }
        if (k < n) {
            best = Math.max(best, nums[k]); // remove exactly k numbers: nums[k] is on top
        }
        return best;
    }
}
