class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        long[] sorted = prefix.clone(); // coordinate compression: rank = position in the sorted array + 1
        Arrays.sort(sorted);
        int[] tree = new int[n + 2];
        int count = 0;
        for (long p : prefix) {
            // earlier prefixes q with lower <= p - q <= upper, that is q in [p - upper, p - lower]
            int hi = upperBound(sorted, p - lower); // number of sorted values <= p - lower
            int lo = lowerBound(sorted, p - upper); // number of sorted values <  p - upper
            count += query(tree, hi) - query(tree, lo);
            for (int x = lowerBound(sorted, p) + 1; x < tree.length; x += x & -x) {
                tree[x]++; // record p
            }
        }
        return count;
    }

    private int query(int[] tree, int x) {
        int sum = 0;
        for (; x > 0; x -= x & -x) {
            sum += tree[x];
        }
        return sum;
    }

    /** Number of values strictly below target. */
    private int lowerBound(long[] a, long target) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    /** Number of values less than or equal to target. */
    private int upperBound(long[] a, long target) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] <= target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
