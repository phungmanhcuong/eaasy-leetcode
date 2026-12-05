class Solution {
    public double champagneTower(int poured, int query_row, int query_glass) {
        double[] row = new double[query_row + 1];
        row[0] = poured;
        for (int r = 0; r < query_row; r++) {
            // right to left: glass c + 1 of the next row is written before glass c of this row is replaced
            for (int c = r; c >= 0; c--) {
                double half = Math.max(0.0, row[c] - 1.0) / 2;
                row[c + 1] += half;
                row[c] = half; // becomes the left child's share from this parent
            }
        }
        return Math.min(1.0, row[query_glass]);
    }
}
