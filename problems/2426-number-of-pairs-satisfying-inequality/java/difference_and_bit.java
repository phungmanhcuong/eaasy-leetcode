class Solution {
    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int n = nums1.length;
        int[] d = new int[n];
        for (int i = 0; i < n; i++) {
            d[i] = nums1[i] - nums2[i]; // the condition becomes d[i] <= d[j] + diff
        }
        int[] sorted = d.clone();
        Arrays.sort(sorted);
        long[] tree = new long[n + 1]; // Fenwick tree over positions in `sorted`
        long pairs = 0;
        for (int j = 0; j < n; j++) {
            int upto = countAtMost(sorted, (long) d[j] + diff); // how many sorted values are <= d[j] + diff
            for (int k = upto; k > 0; k -= k & -k) {
                pairs += tree[k]; // earlier d[i] that are small enough
            }
            int pos = countAtMost(sorted, d[j]); // d[j]'s place (1-based, last copy)
            for (int k = pos; k <= n; k += k & -k) {
                tree[k]++;
            }
        }
        return pairs;
    }

    private int countAtMost(int[] sorted, long v) {
        int lo = 0;
        int hi = sorted.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (sorted[mid] <= v) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
