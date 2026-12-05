class Solution {
    public int maximumLength(int[] nums, int k) {
        int n = nums.length;
        int[][] best = new int[n][k + 1]; // best[i][j]: ends at i, j changes used
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= k; j++) {
                best[i][j] = 1; // nums[i] alone
                for (int p = 0; p < i; p++) {
                    if (nums[p] == nums[i]) {
                        best[i][j] = Math.max(best[i][j], best[p][j] + 1); // no change needed
                    } else if (j > 0) {
                        best[i][j] = Math.max(best[i][j], best[p][j - 1] + 1); // one more change
                    }
                }
                ans = Math.max(ans, best[i][j]);
            }
        }
        return ans;
    }
}
