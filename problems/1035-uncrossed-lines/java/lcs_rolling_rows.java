class Solution {
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n = nums2.length;
        int[] prev = new int[n + 1]; // best for the processed prefix of nums1 and each prefix of nums2
        for (int x : nums1) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                if (x == nums2[j - 1]) {
                    cur[j] = prev[j - 1] + 1; // draw a line between these two
                } else {
                    cur[j] = Math.max(prev[j], cur[j - 1]); // leave one of them unmatched
                }
            }
            prev = cur;
        }
        return prev[n];
    }
}
