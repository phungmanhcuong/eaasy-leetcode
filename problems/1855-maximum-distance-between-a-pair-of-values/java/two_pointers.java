class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int i = 0;
        int j = 0;
        int best = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] <= nums2[j]) {
                best = Math.max(best, j - i); // a valid pair (j < i gives a negative distance, never chosen)
                j++; // try to go further
            } else {
                i++; // nums1[i] too big: a smaller one comes next
            }
        }
        return best;
    }
}
