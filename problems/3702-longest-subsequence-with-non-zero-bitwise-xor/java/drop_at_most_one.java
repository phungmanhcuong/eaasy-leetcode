class Solution {
    public int longestSubsequence(int[] nums) {
        int x = 0;
        boolean anyNonZero = false;
        for (int v : nums) {
            x ^= v;
            anyNonZero |= v != 0;
        }
        if (x != 0) {
            return nums.length; // everything already works
        }
        return anyNonZero ? nums.length - 1 : 0; // drop one non-zero number
    }
}
