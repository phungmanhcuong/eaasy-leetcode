class Solution {
    public int dominantIndex(int[] nums) {
        int best = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[best]) {
                best = i;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (i != best && nums[best] < 2 * nums[i]) {
                return -1;
            }
        }
        return best;
    }
}
