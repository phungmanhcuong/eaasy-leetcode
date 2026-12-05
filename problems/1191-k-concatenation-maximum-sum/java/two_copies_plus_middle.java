class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        final long mod = 1_000_000_007;
        long total = 0;
        for (int x : arr) {
            total += x;
        }
        int copies = Math.min(k, 2);
        long best = 0; // the empty subarray is allowed
        long current = 0;
        for (int i = 0; i < copies * arr.length; i++) { // Kadane over one or two copies
            current = Math.max(current + arr[i % arr.length], 0);
            best = Math.max(best, current);
        }
        if (k > 2 && total > 0) {
            best += (k - 2) * total; // every additional whole copy in the middle adds the total
        }
        return (int) (best % mod);
    }
}
