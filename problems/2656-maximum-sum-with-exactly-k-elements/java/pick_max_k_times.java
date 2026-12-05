class Solution {
    public int maximizeSum(int[] nums, int k) {
        int m = 0;
        for (int x : nums) {
            m = Math.max(m, x);
        }
        return m * k + k * (k - 1) / 2; // m + (m + 1) + ... + (m + k - 1)
    }
}
