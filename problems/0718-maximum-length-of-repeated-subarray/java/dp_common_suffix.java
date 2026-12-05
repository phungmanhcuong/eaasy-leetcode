class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] dp = new int[n + 1]; // dp[j]: longest common suffix of nums1[0..i) and nums2[0..j)
        int best = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = n; j >= 1; j--) { // right to left: dp[j - 1] still belongs to the previous row
                dp[j] = nums1[i - 1] == nums2[j - 1] ? dp[j - 1] + 1 : 0;
                best = Math.max(best, dp[j]);
            }
        }
        return best;
    }
}
