class Solution {
    public int maxFrequency(int[] nums, int k, int numOperations) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int best = 0;
        for (int x : a) {
            for (long v : new long[] {x, (long) x + k}) { // a present value, or the edge of x's reach
                int near = countUpTo(a, v + k) - countUpTo(a, v - k - 1); // numbers within k of v
                int equal = countUpTo(a, v) - countUpTo(a, v - 1);
                best = Math.max(best, equal + Math.min(numOperations, near - equal));
            }
        }
        return best;
    }

    /** How many numbers are at most v. */
    private int countUpTo(int[] a, long v) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] <= v) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
