class Solution {
    public int maxCollectedFruits(int[][] fruits) {
        int n = fruits.length;
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += fruits[i][i]; // the first child must walk the diagonal
        }
        total += upperPath(fruits); // the child starting top-right, moving down
        int[][] flipped = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                flipped[i][j] = fruits[j][i]; // the bottom-left child is the same after flipping the grid
            }
        }
        total += upperPath(flipped);
        return total;
    }

    /** Most fruit for the child going from (0, n-1) down to (n-1, n-1), staying above the diagonal. */
    private int upperPath(int[][] g) {
        int n = g.length;
        int[][] best = new int[n][n];
        for (int[] row : best) {
            Arrays.fill(row, -1);
        }
        best[0][n - 1] = g[0][n - 1];
        for (int i = 1; i < n - 1; i++) {
            for (int j = Math.max(i + 1, n - 1 - i); j < n; j++) { // above the diagonal and reachable
                int prev = -1;
                for (int dj = -1; dj <= 1; dj++) {
                    int pj = j + dj;
                    if (pj >= 0 && pj < n) {
                        prev = Math.max(prev, best[i - 1][pj]);
                    }
                }
                if (prev >= 0) {
                    best[i][j] = prev + g[i][j];
                }
            }
        }
        return best[n - 2][n - 1]; // the last step goes onto the diagonal corner, already counted
    }
}
