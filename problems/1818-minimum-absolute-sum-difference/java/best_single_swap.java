class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] sorted = nums1.clone();
        Arrays.sort(sorted);
        long total = 0;
        int bestSaving = 0;
        for (int i = 0; i < n; i++) {
            int diff = Math.abs(nums1[i] - nums2[i]);
            total += diff;
            int lo = 0;
            int hi = n; // first value >= nums2[i]
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (sorted[mid] < nums2[i]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (lo < n) { // the closest value from above
                bestSaving = Math.max(bestSaving, diff - (sorted[lo] - nums2[i]));
            }
            if (lo > 0) { // the closest value from below
                bestSaving = Math.max(bestSaving, diff - (nums2[i] - sorted[lo - 1]));
            }
        }
        return (int) ((total - bestSaving) % 1_000_000_007);
    }
}
