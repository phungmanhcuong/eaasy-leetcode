class Solution {
    public int peakValleyDifference(int[] nums) {
        int diff = 0;
        for (int i = 1; i + 1 < nums.length; i++) {
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                diff += nums[i]; // a peak
            } else if (nums[i] < nums[i - 1] && nums[i] < nums[i + 1]) {
                diff -= nums[i]; // a valley
            }
        }
        return diff;
    }
}
