class Solution {
    public long sellingWood(int m, int n, int[][] prices) {
        long[][] best = new long[m + 1][n + 1]; // best[h][w]: most money for an h x w piece
        for (int[] p : prices) {
            best[p[0]][p[1]] = Math.max(best[p[0]][p[1]], p[2]); // sell it whole
        }
        for (int h = 1; h <= m; h++) {
            for (int w = 1; w <= n; w++) {
                for (int a = 1; a <= h / 2; a++) {
                    best[h][w] = Math.max(best[h][w], best[a][w] + best[h - a][w]); // a horizontal cut
                }
                for (int b = 1; b <= w / 2; b++) {
                    best[h][w] = Math.max(best[h][w], best[h][b] + best[h][w - b]); // a vertical cut
                }
            }
        }
        return best[m][n];
    }
}
