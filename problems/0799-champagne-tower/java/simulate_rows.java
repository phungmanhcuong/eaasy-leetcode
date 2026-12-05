class Solution {
    public double champagneTower(int poured, int query_row, int query_glass) {
        double[][] arrived = new double[query_row + 2][query_row + 2]; // total amount that reaches each glass
        arrived[0][0] = poured;
        for (int r = 0; r < query_row; r++) {
            for (int c = 0; c <= r; c++) {
                double excess = arrived[r][c] - 1.0; // a glass keeps one cup
                if (excess > 0) {
                    arrived[r + 1][c] += excess / 2;
                    arrived[r + 1][c + 1] += excess / 2;
                }
            }
        }
        return Math.min(1.0, arrived[query_row][query_glass]);
    }
}
