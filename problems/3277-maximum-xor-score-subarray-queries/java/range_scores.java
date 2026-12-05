class Solution {
    public int[] maximumSubarrayXor(int[] nums, int[][] queries) {
        int n = nums.length;
        int[][] score = new int[n][n]; // score of nums[i..j]
        int[][] best = new int[n][n]; // best score of any subarray inside nums[i..j]
        for (int i = n - 1; i >= 0; i--) {
            score[i][i] = nums[i];
            best[i][i] = nums[i];
            for (int j = i + 1; j < n; j++) {
                score[i][j] = score[i][j - 1] ^ score[i + 1][j];
                best[i][j] = Math.max(score[i][j], Math.max(best[i][j - 1], best[i + 1][j]));
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            res[q] = best[queries[q][0]][queries[q][1]];
        }
        return res;
    }
}
