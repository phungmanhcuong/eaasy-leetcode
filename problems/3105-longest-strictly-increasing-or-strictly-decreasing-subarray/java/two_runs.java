class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int up = 1; // increasing run ending here
        int down = 1; // decreasing run ending here
        int best = 1;
        for (int i = 1; i < nums.length; i++) {
            up = nums[i] > nums[i - 1] ? up + 1 : 1;
            down = nums[i] < nums[i - 1] ? down + 1 : 1;
            best = Math.max(best, Math.max(up, down));
        }
        return best;
    }
}
