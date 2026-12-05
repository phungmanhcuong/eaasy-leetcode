class Solution {
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        int[][] arm = new int[n][n]; // the shortest of the four runs of ones through each cell
        for (int[] row : arm) {
            Arrays.fill(row, n);
        }
        for (int[] m : mines) {
            arm[m[0]][m[1]] = 0;
        }
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = 0;
            int up = 0;
            int down = 0;
            for (int j = 0, k = n - 1; j < n; j++, k--) {
                // row i left to right and right to left; column i top to bottom and bottom to top
                left = arm[i][j] == 0 ? 0 : left + 1;
                arm[i][j] = Math.min(arm[i][j], left);
                right = arm[i][k] == 0 ? 0 : right + 1;
                arm[i][k] = Math.min(arm[i][k], right);
                up = arm[j][i] == 0 ? 0 : up + 1;
                arm[j][i] = Math.min(arm[j][i], up);
                down = arm[k][i] == 0 ? 0 : down + 1;
                arm[k][i] = Math.min(arm[k][i], down);
            }
        }
        int best = 0;
        for (int[] row : arm) {
            for (int x : row) {
                best = Math.max(best, x);
            }
        }
        return best;
    }
}
