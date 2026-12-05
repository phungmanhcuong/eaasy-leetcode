class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        final long mod = 1_000_000_007;
        long total = 0;
        long bestPrefix = 0; // best sum of a (possibly empty) prefix
        long bestInside = 0; // best subarray inside one copy (possibly empty)
        long current = 0;
        for (int x : arr) {
            total += x;
            bestPrefix = Math.max(bestPrefix, total);
            current = Math.max(current + x, 0);
            bestInside = Math.max(bestInside, current);
        }
        long bestSuffix = 0;
        long running = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            running += arr[i];
            bestSuffix = Math.max(bestSuffix, running);
        }
        long best = bestInside;
        if (k >= 2) {
            // a suffix of one copy, whole copies in between (only if they help), a prefix of another copy
            best = Math.max(best, bestSuffix + bestPrefix + (k - 2) * Math.max(total, 0));
        }
        return (int) (best % mod);
    }
}
