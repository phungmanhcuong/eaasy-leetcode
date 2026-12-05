class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int total = nums1.length + nums2.length;
        if (total % 2 == 1) {
            return kth(nums1, 0, nums2, 0, total / 2 + 1);
        }
        return (kth(nums1, 0, nums2, 0, total / 2) + (double) kth(nums1, 0, nums2, 0, total / 2 + 1)) / 2;
    }

    /** The k-th smallest (k starts at 1) of a[i..] and b[j..] together. */
    private int kth(int[] a, int i, int[] b, int j, int k) {
        while (true) {
            if (i == a.length) {
                return b[j + k - 1];
            }
            if (j == b.length) {
                return a[i + k - 1];
            }
            if (k == 1) {
                return Math.min(a[i], b[j]);
            }
            int step = k / 2;
            int ni = Math.min(i + step, a.length) - 1; // last index looked at in a
            int nj = Math.min(j + step, b.length) - 1; // last index looked at in b
            if (a[ni] <= b[nj]) {
                k -= ni - i + 1; // a[i..ni] are all among the k-1 smallest: drop them
                i = ni + 1;
            } else {
                k -= nj - j + 1;
                j = nj + 1;
            }
        }
    }
}
