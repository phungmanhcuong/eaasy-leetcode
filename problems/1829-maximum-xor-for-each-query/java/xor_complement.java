class Solution {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int mask = (1 << maximumBit) - 1; // all ones in the allowed bits
        int x = 0;
        for (int v : nums) {
            x ^= v;
        }
        int n = nums.length;
        int[] res = new int[n];
        for (int q = 0; q < n; q++) {
            res[q] = x ^ mask; // x ^ k is largest when it is all ones
            x ^= nums[n - 1 - q]; // remove the last number for the next query
        }
        return res;
    }
}
