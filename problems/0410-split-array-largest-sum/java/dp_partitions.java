class Solution {
    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        // best[j][i]: smallest possible largest part when the first i numbers are split into j parts
        int[][] best = new int[k + 1][n + 1];
        for (int[] row : best) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        best[0][0] = 0;
        for (int j = 1; j <= k; j++) {
            for (int i = j; i <= n; i++) {
                for (int cut = j - 1; cut < i; cut++) { // the last part is nums[cut..i-1]
                    if (best[j - 1][cut] != Integer.MAX_VALUE) {
                        int worst = Math.max(best[j - 1][cut], prefix[i] - prefix[cut]);
                        best[j][i] = Math.min(best[j][i], worst);
                    }
                }
            }
        }
        return best[k][n];
    }
}
