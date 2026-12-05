class Solution {
    public double separateSquares(int[][] squares) {
        double total = 0;
        double lo = Double.MAX_VALUE;
        double hi = 0;
        for (int[] s : squares) {
            total += (double) s[2] * s[2];
            lo = Math.min(lo, s[1]);
            hi = Math.max(hi, (double) s[1] + s[2]);
        }
        for (int it = 0; it < 100; it++) { // each step halves the range
            double mid = (lo + hi) / 2;
            if (below(squares, mid) * 2 >= total) {
                hi = mid; // at least half is below: the line can go lower
            } else {
                lo = mid;
            }
        }
        return hi;
    }

    private double below(int[][] squares, double h) {
        double area = 0;
        for (int[] s : squares) {
            double part = Math.min(Math.max(h - s[1], 0), s[2]); // how much of this square's height is below h
            area += part * s[2];
        }
        return area;
    }
}
