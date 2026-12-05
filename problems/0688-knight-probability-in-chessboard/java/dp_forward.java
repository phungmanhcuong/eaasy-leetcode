class Solution {
    private static final int[][] MOVES = {{1, 2}, {2, 1}, {-1, 2}, {-2, 1}, {1, -2}, {2, -1}, {-1, -2}, {-2, -1}};

    public double knightProbability(int n, int k, int row, int column) {
        double[][] prob = new double[n][n]; // prob[r][c]: probability of being on (r, c) after the moves so far
        prob[row][column] = 1.0;
        for (int step = 0; step < k; step++) {
            double[][] next = new double[n][n];
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (prob[r][c] == 0) {
                        continue;
                    }
                    for (int[] m : MOVES) {
                        int nr = r + m[0];
                        int nc = c + m[1];
                        if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                            next[nr][nc] += prob[r][c] / 8; // mass that leaves the board is simply dropped
                        }
                    }
                }
            }
            prob = next;
        }
        double total = 0;
        for (double[] line : prob) {
            for (double p : line) {
                total += p;
            }
        }
        return total;
    }
}
