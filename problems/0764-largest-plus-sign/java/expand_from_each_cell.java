class Solution {
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        boolean[][] mined = new boolean[n][n];
        for (int[] m : mines) {
            mined[m[0]][m[1]] = true;
        }
        int best = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int order = 0;
                // order k needs the four cells at distance k - 1 from the centre
                while (r - order >= 0 && r + order < n && c - order >= 0 && c + order < n
                        && !mined[r - order][c] && !mined[r + order][c]
                        && !mined[r][c - order] && !mined[r][c + order]) {
                    order++;
                }
                best = Math.max(best, order);
            }
        }
        return best;
    }
}
