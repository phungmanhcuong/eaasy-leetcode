class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int best = 1;
        int run = 1; // length of the increasing run that ends at the current element
        for (int i = 1; i < nums.length; i++) {
            run = nums[i] > nums[i - 1] ? run + 1 : 1;
            best = Math.max(best, run);
        }
        return best;
    }
}
