class Solution {
    public int maxProduct(int[] nums) {
        int best = nums[0];
        int high = 1; // largest product of a subarray ending at the previous index (1: nothing taken yet)
        int low = 1; // smallest (most negative) such product
        for (int x : nums) {
            int a = high * x;
            int b = low * x;
            high = Math.max(x, Math.max(a, b)); // start fresh, or extend either extreme
            low = Math.min(x, Math.min(a, b));
            best = Math.max(best, high);
        }
        return best;
    }
}
