class Solution {
    public int reversePairs(int[] nums) {
        int n = nums.length;
        long[] sorted = new long[n];
        for (int i = 0; i < n; i++) {
            sorted[i] = nums[i];
        }
        Arrays.sort(sorted); // ranks 1..n by position in this array
        int[] tree = new int[n + 1];
        int count = 0;
        for (int j = 0; j < n; j++) {
            // earlier elements greater than 2 * nums[j]: all earlier ones minus those <= 2 * nums[j]
            int atMost = upperBound(sorted, 2L * nums[j]);
            count += j - query(tree, atMost);
            for (int x = lowerBound(sorted, nums[j]) + 1; x <= n; x += x & -x) {
                tree[x]++; // record nums[j]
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
