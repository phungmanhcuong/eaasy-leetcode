class Solution {
    public int findKOr(int[] nums, int k) {
        int result = 0;
        for (int b = 0; b < 31; b++) {
            int have = 0;
            for (int x : nums) {
                have += x >> b & 1;
            }
            if (have >= k) {
                result |= 1 << b; // enough numbers have this bit
            }
        }
        return result;
    }
}
