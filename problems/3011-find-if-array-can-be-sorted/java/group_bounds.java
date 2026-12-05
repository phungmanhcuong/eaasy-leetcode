class Solution {
    public boolean canSortArray(int[] nums) {
        int prevMax = Integer.MIN_VALUE; // largest number of the previous run
        int i = 0;
        while (i < nums.length) {
            int bits = Integer.bitCount(nums[i]);
            int min = nums[i];
            int max = nums[i];
            int j = i;
            while (j < nums.length && Integer.bitCount(nums[j]) == bits) { // one run
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                j++;
            }
            if (min < prevMax) {
                return false; // this run would have to move past the previous one
            }
            prevMax = max;
            i = j;
        }
        return true;
    }
}
