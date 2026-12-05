class Solution {
    public int removeDuplicates(int[] nums) {
        return keepAtMost(nums, 1);
    }

    /** Keeps at most k copies of each value of a sorted array; returns the new length. */
    private int keepAtMost(int[] nums, int k) {
        int write = 0;
        for (int x : nums) {
            // x is a (k+1)-th copy exactly when the value k places back in the result equals x
            if (write < k || nums[write - k] != x) {
                nums[write++] = x;
            }
        }
        return write;
    }
}
