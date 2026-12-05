class Solution {
    public int stoneGameVII(int[] stones) {
        int n = stones.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }
        int[][] best = new int[n][n]; // best[i][j]: (mover's score) - (other's score) on stones i..j
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                int takeLeft = (prefix[j + 1] - prefix[i + 1]) - best[i + 1][j]; // remove stone i, score i+1..j
                int takeRight = (prefix[j] - prefix[i]) - best[i][j - 1]; // remove stone j, score i..j-1
                best[i][j] = Math.max(takeLeft, takeRight);
            }
        }
        return best[0][n - 1];
    }
}
