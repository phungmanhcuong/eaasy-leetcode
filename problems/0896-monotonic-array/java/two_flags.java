class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean rises = false;
        boolean falls = false;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                rises = true;
            } else if (nums[i] < nums[i - 1]) {
                falls = true;
            }
        }
        return !(rises && falls); // monotone unless it goes both ways
    }
}
