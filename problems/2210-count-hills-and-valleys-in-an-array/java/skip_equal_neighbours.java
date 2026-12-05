class Solution {
    public int countHillValley(int[] nums) {
        int count = 0;
        int left = nums[0]; // the last value different from the current run
        for (int i = 1; i + 1 < nums.length; i++) {
            if (nums[i] == nums[i + 1]) {
                continue; // the run goes on: judge it at its last number
            }
            if ((nums[i] > left && nums[i] > nums[i + 1]) || (nums[i] < left && nums[i] < nums[i + 1])) {
                count++;
            }
            if (nums[i] != left) {
                left = nums[i];
            }
        }
        return count;
    }
}
