class Solution {
    public int minSpaceWastedKResizing(int[] nums, int k) {
        int n = nums.length;
        final int none = Integer.MAX_VALUE / 2;
        int[][] waste = new int[n][n]; // waste[i][j]: one size for times i..j (the largest), minus what is used
        for (int i = 0; i < n; i++) {
            int max = 0;
            int sum = 0;
            for (int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                sum += nums[j];
                waste[i][j] = max * (j - i + 1) - sum;
            }
        }
        int[][] best = new int[n + 1][k + 2]; // best[i][b]: times 0..i-1 split into b blocks
        for (int[] row : best) {
            Arrays.fill(row, none);
        }
        best[0][0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int b = 1; b <= k + 1; b++) {
                for (int start = b - 1; start < i; start++) { // the last block is times start..i-1
                    if (best[start][b - 1] < none) {
                        best[i][b] = Math.min(best[i][b], best[start][b - 1] + waste[start][i - 1]);
                    }
                }
            }
        }
        int answer = none;
        for (int b = 1; b <= k + 1; b++) {
            answer = Math.min(answer, best[n][b]); // using fewer resizes is allowed
        }
        return answer;
    }
}
