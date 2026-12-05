class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        long[] d = new long[n];
        long total = 0;
        long top = 0;
        for (int i = 0; i < n; i++) {
            d[i] = Math.abs(nums1[i] - nums2[i]); // only the gap between the two numbers matters
            total += d[i];
            top = Math.max(top, d[i]);
        }
        long k = (long) k1 + k2; // both budgets just shrink a gap by 1
        if (total <= k) {
            return 0;
        }
        long lo = 0;
        long hi = top;
        while (lo < hi) { // the lowest level we can cut every gap down to
            long mid = (lo + hi) / 2;
            long cost = 0;
            for (long x : d) {
                cost += Math.max(0, x - mid);
            }
            if (cost <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        long left = k;
        for (int i = 0; i < n; i++) {
            if (d[i] > lo) {
                left -= d[i] - lo;
                d[i] = lo;
            }
        }
        long sum = 0;
        for (long x : d) {
            if (x == lo && left > 0 && lo > 0) {
                x--; // spend the rest on gaps sitting at the level
                left--;
            }
            sum += x * x;
        }
        return sum;
    }
}
