class Solution {
    public int maximumLength(int[] nums, int k) {
        int[][] best = new int[k][k]; // best[a][b]: ends with remainder b, the one before had remainder a
        int ans = 0;
        for (int x : nums) {
            int r = x % k;
            for (int a = 0; a < k; a++) {
                best[a][r] = best[r][a] + 1; // the one before ended with a, after r: so it alternates r, a, r, ...
                ans = Math.max(ans, best[a][r]);
            }
        }
        return ans;
    }
}
