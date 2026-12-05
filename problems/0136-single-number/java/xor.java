class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;
        for (int x : nums) {
            res ^= x; // equal values cancel: x ^ x = 0
        }
        return res;
    }
}
