class Solution {
    public int repeatedNTimes(int[] nums) {
        for (int gap = 1; gap <= 3; gap++) {
            for (int i = 0; i + gap < nums.length; i++) {
                if (nums[i] == nums[i + gap]) {
                    return nums[i]; // two equal values at distance 1, 2 or 3 must exist
                }
            }
        }
        return -1; // not reached
    }
}
