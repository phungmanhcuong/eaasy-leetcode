class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        int len = 0; // nums[0 .. len - 1] is the answer so far (written in place)
        for (int x : nums) {
            if (len < k || nums[len - k] != x) { // fewer than k copies of x kept
                nums[len++] = x;
            }
        }
        return Arrays.copyOf(nums, len);
    }
}
