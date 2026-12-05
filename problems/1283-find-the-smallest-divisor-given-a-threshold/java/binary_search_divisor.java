class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int lo = 1;
        int hi = 0;
        for (int x : nums) {
            hi = Math.max(hi, x); // with the largest number as divisor every quotient is 1
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            long sum = 0;
            for (int x : nums) {
                sum += (x + mid - 1) / mid; // x / mid rounded up
            }
            if (sum <= threshold) {
                hi = mid; // good enough: try a smaller divisor
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
