class Solution {
    public boolean canBeIncreasing(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] <= nums[i - 1]) { // the first problem: one of these two must go
                return increasingWithout(nums, i - 1) || increasingWithout(nums, i);
            }
        }
        return true; // already strictly increasing: removing any number keeps it so
    }

    private boolean increasingWithout(int[] nums, int skip) {
        int prev = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (i == skip) {
                continue;
            }
            if (nums[i] <= prev) {
                return false;
            }
            prev = nums[i];
        }
        return true;
    }
}
