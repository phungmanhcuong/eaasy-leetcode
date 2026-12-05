class Solution {
    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        return Math.max(bestTotal(nums1, nums2), bestTotal(nums2, nums1));
    }

    /** The best sum of `a` after swapping in one stretch of `b` (or nothing). */
    private int bestTotal(int[] a, int[] b) {
        int sum = 0;
        int gain = 0; // the best gain of a stretch ending here
        int bestGain = 0; // swapping nothing gains 0
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            gain = Math.max(0, gain) + (b[i] - a[i]); // Kadane on the differences
            bestGain = Math.max(bestGain, gain);
        }
        return sum + bestGain;
    }
}
