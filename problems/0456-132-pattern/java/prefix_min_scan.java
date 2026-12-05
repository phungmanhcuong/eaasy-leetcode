class Solution {
    public boolean find132pattern(int[] nums) {
        int minBefore = Integer.MAX_VALUE; // smallest value at an index < j: the best '1' for this j
        for (int j = 0; j < nums.length; j++) {
            if (minBefore < nums[j]) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (minBefore < nums[k] && nums[k] < nums[j]) {
                        return true;
                    }
                }
            }
            minBefore = Math.min(minBefore, nums[j]);
        }
        return false;
    }
}
