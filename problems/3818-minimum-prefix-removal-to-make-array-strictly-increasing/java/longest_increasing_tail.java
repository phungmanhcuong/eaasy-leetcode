class Solution {
    public int minimumPrefixLength(int[] nums) {
        int i = nums.length - 1;
        while (i > 0 && nums[i - 1] < nums[i]) {
            i--; // the increasing tail still grows to the left
        }
        return i; // remove everything before the tail
    }
}
