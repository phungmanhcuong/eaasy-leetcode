class Solution {
    public int minimumK(int[] nums) {
        int lo = 1;
        int hi = 100_000; // always enough: each number needs one operation and n <= k^2
        while (lo < hi) {
            int k = (lo + hi) / 2;
            if (ops(nums, k) <= (long) k * k) {
                hi = k;
            } else {
                lo = k + 1;
            }
        }
        return lo;
    }

    private long ops(int[] nums, int k) {
        long total = 0;
        for (int x : nums) {
            total += (x + k - 1) / k; // subtractions of k until x is at most 0
        }
        return total;
    }
}
