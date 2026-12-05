class Solution {
    public int subsetXORSum(int[] nums) {
        int or = 0;
        for (int x : nums) {
            or |= x; // every bit that appears somewhere
        }
        return or << (nums.length - 1); // each such bit is set in half of the 2^n subsets
    }
}
