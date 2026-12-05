class Solution {
    public long[] resultArray(int[] nums, int k) {
        long[] total = new long[k];
        long[] ending = new long[k]; // subarrays ending here, by product mod k
        for (int x : nums) {
            int r = x % k;
            long[] next = new long[k];
            for (int p = 0; p < k; p++) {
                next[p * r % k] += ending[p]; // extend each one by x
            }
            next[r]++; // x alone
            ending = next;
            for (int p = 0; p < k; p++) {
                total[p] += ending[p];
            }
        }
        return total;
    }
}
