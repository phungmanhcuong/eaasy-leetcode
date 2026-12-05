class Solution {
    public int minimumLines(int[][] stockPrices) {
        int n = stockPrices.length;
        if (n == 1) {
            return 0;
        }
        int[][] p = stockPrices.clone();
        Arrays.sort(p, (a, b) -> Integer.compare(a[0], b[0])); // by day
        int lines = 1;
        for (int i = 2; i < n; i++) {
            long dx1 = p[i - 1][0] - p[i - 2][0];
            long dy1 = p[i - 1][1] - p[i - 2][1];
            long dx2 = p[i][0] - p[i - 1][0];
            long dy2 = p[i][1] - p[i - 1][1];
            if (dy1 * dx2 != dy2 * dx1) { // dy1/dx1 != dy2/dx2, without dividing
                lines++;
            }
        }
        return lines;
    }
}
