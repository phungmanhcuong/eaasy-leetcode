class Solution {
    public long goodTriplets(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] pos2 = new int[n];
        for (int i = 0; i < n; i++) {
            pos2[nums2[i]] = i;
        }
        long[] tree = new long[n + 1]; // Fenwick tree over positions in nums2
        long total = 0;
        for (int i = 0; i < n; i++) {
            int p = pos2[nums1[i]]; // where this value sits in nums2
            long before = 0; // values earlier in nums1 that are also earlier in nums2
            for (int j = p; j > 0; j -= j & -j) {
                before += tree[j];
            }
            // values later in nums1: n - 1 - i; of those, later in nums2 too: (n - 1 - p) - (i - before)
            long after = (n - 1 - p) - (i - before);
            total += before * after; // this value as the middle of the triplet
            for (int j = p + 1; j <= n; j += j & -j) {
                tree[j]++;
            }
        }
        return total;
    }
}
