class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int best = 0;
        int anchor = 0; // first index of the current run
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i - 1] >= nums[i]) {
                anchor = i; // the run is broken: a new one starts here
            }
            best = Math.max(best, i - anchor + 1);
        }
        return best;
    }
}
