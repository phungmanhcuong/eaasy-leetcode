class Solution {
    public int minOperations(int[] nums, int k) {
        int x = k;
        for (int v : nums) {
            x ^= v; // bits still left over are the ones that differ from k
        }
        return Integer.bitCount(x); // one flip per differing bit
    }
}
