class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int best = nums[0];
        int left = 1; // product of the current zero-free block, read from the left
        int right = 1; // the same, read from the right
        for (int i = 0; i < n; i++) {
            left = (left == 0 ? 1 : left) * nums[i]; // a zero starts a new block
            right = (right == 0 ? 1 : right) * nums[n - 1 - i];
            best = Math.max(best, Math.max(left, right));
        }
        return best;
    }
}
