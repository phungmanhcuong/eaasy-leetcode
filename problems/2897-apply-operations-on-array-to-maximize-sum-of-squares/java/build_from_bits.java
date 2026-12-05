class Solution {
    public int maxSum(List<Integer> nums, int k) {
        final long mod = 1_000_000_007;
        int[] count = new int[31]; // how many numbers have each bit
        for (int x : nums) {
            for (int b = 0; b < 31; b++) {
                count[b] += x >> b & 1;
            }
        }
        long total = 0;
        for (int i = 0; i < k; i++) {
            long v = 0;
            for (int b = 0; b < 31; b++) {
                if (count[b] > 0) {
                    count[b]--;
                    v |= 1L << b; // this number takes every bit still available
                }
            }
            total = (total + v % mod * (v % mod)) % mod;
        }
        return (int) total;
    }
}
