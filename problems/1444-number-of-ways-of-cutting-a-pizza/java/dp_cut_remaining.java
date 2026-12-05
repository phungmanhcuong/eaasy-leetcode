class Solution {
    public int ways(String[] pizza, int k) {
        final int mod = 1_000_000_007;
        int rows = pizza.length;
        int cols = pizza[0].length();
        int[][] apples = new int[rows + 1][cols + 1]; // apples[r][c]: apples in the piece from (r, c) to the corner
        for (int r = rows - 1; r >= 0; r--) {
            for (int c = cols - 1; c >= 0; c--) {
                apples[r][c] = (pizza[r].charAt(c) == 'A' ? 1 : 0)
                    + apples[r + 1][c] + apples[r][c + 1] - apples[r + 1][c + 1];
            }
        }
        long[][] ways = new long[rows][cols]; // ways to cut the piece from (r, c) into the pieces still needed
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                ways[r][c] = apples[r][c] > 0 ? 1 : 0; // one piece needed: it just needs an apple
            }
        }
        for (int pieces = 2; pieces <= k; pieces++) {
            long[][] next = new long[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    long total = 0;
                    for (int nr = r + 1; nr < rows; nr++) { // horizontal cut: give away rows r .. nr - 1
                        if (apples[r][c] - apples[nr][c] > 0) {
                            total += ways[nr][c];
                        }
                    }
                    for (int nc = c + 1; nc < cols; nc++) { // vertical cut: give away columns c .. nc - 1
                        if (apples[r][c] - apples[r][nc] > 0) {
                            total += ways[r][nc];
                        }
                    }
                    next[r][c] = total % mod;
                }
            }
            ways = next;
        }
        return (int) ways[0][0];
    }
}
