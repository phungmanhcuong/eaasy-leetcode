class Solution {
    public boolean isMonotonic(int[] nums) {
        int n = nums.length;
        boolean increasing = nums[0] <= nums[n - 1]; // the only direction the array could have
        for (int i = 1; i < n; i++) {
            if (increasing ? nums[i] < nums[i - 1] : nums[i] > nums[i - 1]) {
                return false;
            }
        }
        return true;
    }
}
