class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int best = 0;
        // offset = (index in nums1) - (index in nums2) for the positions that face each other
        for (int offset = -(n - 1); offset <= m - 1; offset++) {
            int run = 0;
            for (int j = Math.max(0, -offset); j < n && j + offset < m; j++) {
                run = nums1[j + offset] == nums2[j] ? run + 1 : 0;
                best = Math.max(best, run);
            }
        }
        return best;
    }
}
