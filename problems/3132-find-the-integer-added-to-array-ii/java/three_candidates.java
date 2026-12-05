class Solution {
    public int minimumAddedInteger(int[] nums1, int[] nums2) {
        int[] a = nums1.clone();
        int[] b = nums2.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        for (int i = 2; i >= 0; i--) { // larger i gives a smaller x
            int x = b[0] - a[i];
            if (fits(a, b, x)) {
                return x;
            }
        }
        return 0; // never reached: some candidate always works
    }

    /** Is b equal to a + x after skipping exactly two numbers of a? */
    private boolean fits(int[] a, int[] b, int x) {
        int j = 0;
        int skipped = 0;
        for (int v : a) {
            if (j < b.length && v + x == b[j]) {
                j++;
            } else if (++skipped > 2) {
                return false;
            }
        }
        return j == b.length;
    }
}
