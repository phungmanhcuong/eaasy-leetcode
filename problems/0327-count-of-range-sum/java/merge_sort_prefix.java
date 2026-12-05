class Solution {
    private long[] prefix;
    private long[] tmp;
    private int lower;
    private int upper;

    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        this.lower = lower;
        this.upper = upper;
        prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        tmp = new long[n + 1];
        return sort(0, n);
    }

    /** Sorts prefix[lo..hi] and returns the number of pairs i < j in it with lower <= prefix[j] - prefix[i] <= upper. */
    private int sort(int lo, int hi) {
        if (lo >= hi) {
            return 0;
        }
        int mid = (lo + hi) >>> 1;
        int count = sort(lo, mid) + sort(mid + 1, hi);
        // for each left value p, the right values in [p + lower, p + upper] form a window that only moves right
        int from = mid + 1;
        int to = mid + 1;
        for (int i = lo; i <= mid; i++) {
            while (from <= hi && prefix[from] - prefix[i] < lower) {
                from++;
            }
            while (to <= hi && prefix[to] - prefix[i] <= upper) {
                to++;
            }
            count += to - from;
        }
        // ordinary merge
        int i = lo;
        int j = mid + 1;
        int k = lo;
        while (i <= mid && j <= hi) {
            tmp[k++] = prefix[i] <= prefix[j] ? prefix[i++] : prefix[j++];
        }
        while (i <= mid) {
            tmp[k++] = prefix[i++];
        }
        while (j <= hi) {
            tmp[k++] = prefix[j++];
        }
        System.arraycopy(tmp, lo, prefix, lo, hi - lo + 1);
        return count;
    }
}
