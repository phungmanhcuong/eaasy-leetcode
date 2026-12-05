class Solution {
    public long distantSubarrays(int[] nums, int goal, int k) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        long total = (long) n * (n + 1) / 2;
        if (k == 0) {
            return total; // every sum is at least 0 away
        }
        long[] sorted = pre.clone();
        Arrays.sort(sorted);
        int[] tree = new int[n + 2];
        long near = 0;
        long lo = (long) goal - k; // a near sum s has lo < s < hi
        long hi = (long) goal + k;
        for (int j = 0; j <= n; j++) {
            // earlier prefixes p with pre[j] - hi < p < pre[j] - lo
            int from = upper(sorted, pre[j] - hi); // first rank with value > pre[j] - hi
            int to = lower(sorted, pre[j] - lo); // first rank with value >= pre[j] - lo
            if (from < to) {
                near += count(tree, to) - count(tree, from);
            }
            int r = lower(sorted, pre[j]);
            for (int p = r + 1; p <= n + 1; p += p & -p) {
                tree[p]++;
            }
        }
        return total - near;
    }

    private int lower(long[] a, long v) { // first index with a[i] >= v
        int l = 0;
        int r = a.length;
        while (l < r) {
            int m = (l + r) / 2;
            if (a[m] < v) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }

    private int upper(long[] a, long v) { // first index with a[i] > v
        int l = 0;
        int r = a.length;
        while (l < r) {
            int m = (l + r) / 2;
            if (a[m] <= v) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }

    private int count(int[] t, int k) { // how many inserted ranks are < k
        int s = 0;
        for (int p = k; p > 0; p -= p & -p) {
            s += t[p];
        }
        return s;
    }
}
