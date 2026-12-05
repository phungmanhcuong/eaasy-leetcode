class Solution {
    public boolean isIdealPermutation(int[] nums) {
        int maxBefore = -1; // maximum of nums[0..i-2]
        for (int i = 2; i < nums.length; i++) {
            maxBefore = Math.max(maxBefore, nums[i - 2]);
            if (maxBefore > nums[i]) {
                return false; // a global inversion between non-neighbours
            }
        }
        return true;
    }
}
