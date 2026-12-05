class Solution {
    public int xorAfterQueries(int[] nums, int[][] queries) {
        final long mod = 1_000_000_007L;
        long[] a = new long[nums.length];
        for (int i = 0; i < a.length; i++) {
            a[i] = nums[i];
        }
        for (int[] q : queries) {
            for (int i = q[0]; i <= q[1]; i += q[2]) { // every k-th index from l to r
                a[i] = a[i] * q[3] % mod;
            }
        }
        long x = 0;
        for (long v : a) {
            x ^= v;
        }
        return (int) x;
    }
}
