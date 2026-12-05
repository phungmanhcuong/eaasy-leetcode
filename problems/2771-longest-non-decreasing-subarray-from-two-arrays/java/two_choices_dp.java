class Solution {
    public int maxNonDecreasingLength(int[] nums1, int[] nums2) {
        int a = 1; // longest run ending at i that takes nums1[i]
        int b = 1; // longest run ending at i that takes nums2[i]
        int best = 1;
        for (int i = 1; i < nums1.length; i++) {
            int na = 1;
            int nb = 1;
            if (nums1[i - 1] <= nums1[i]) {
                na = Math.max(na, a + 1);
            }
            if (nums2[i - 1] <= nums1[i]) {
                na = Math.max(na, b + 1);
            }
            if (nums1[i - 1] <= nums2[i]) {
                nb = Math.max(nb, a + 1);
            }
            if (nums2[i - 1] <= nums2[i]) {
                nb = Math.max(nb, b + 1);
            }
            a = na;
            b = nb;
            best = Math.max(best, Math.max(a, b));
        }
        return best;
    }
}
