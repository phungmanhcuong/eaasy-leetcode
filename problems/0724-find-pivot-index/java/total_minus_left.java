class Solution {
    public int pivotIndex(int[] nums) {
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        int left = 0; // sum of the elements before i
        for (int i = 0; i < nums.length; i++) {
            if (left == total - left - nums[i]) { // right side = everything except the left side and nums[i]
                return i;
            }
            left += nums[i];
        }
        return -1;
    }
}
