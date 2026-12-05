class Solution {
    public int minFallingPathSum(int[][] grid) {
        int n = grid.length;
        int best = 0; // smallest path sum ending in the previous row
        int second = 0; // second smallest
        int bestCol = -1; // column of the smallest
        for (int[] row : grid) {
            int nb = Integer.MAX_VALUE;
            int ns = Integer.MAX_VALUE;
            int nbCol = -1;
            for (int c = 0; c < n; c++) {
                // a different column must be used in the row above: avoid bestCol
                int value = row[c] + (c == bestCol ? second : best);
                if (value < nb) {
                    ns = nb;
                    nb = value;
                    nbCol = c;
                } else if (value < ns) {
                    ns = value;
                }
            }
            best = nb;
            second = ns;
            bestCol = nbCol;
        }
        return best;
    }
}
