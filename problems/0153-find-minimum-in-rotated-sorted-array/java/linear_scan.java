class Solution {
    public int findMin(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[i - 1]) {
                return nums[i]; // the only place where the values drop
            }
        }
        return nums[0]; // no drop: the array is not rotated
    }
}
