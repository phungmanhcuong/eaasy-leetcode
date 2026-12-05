class Solution {
    private int[][] pts;

    public double getMinDistSum(int[][] positions) {
        pts = positions;
        double lo = 0;
        double hi = 100;
        for (int it = 0; it < 100; it++) { // ternary search on x
            double m1 = lo + (hi - lo) / 3;
            double m2 = hi - (hi - lo) / 3;
            if (bestForX(m1) < bestForX(m2)) {
                hi = m2;
            } else {
                lo = m1;
            }
        }
        return bestForX((lo + hi) / 2);
    }

    /** The smallest total distance with the centre's x fixed: ternary search on y. */
    private double bestForX(double x) {
        double lo = 0;
        double hi = 100;
        for (int it = 0; it < 100; it++) {
            double m1 = lo + (hi - lo) / 3;
            double m2 = hi - (hi - lo) / 3;
            if (total(x, m1) < total(x, m2)) {
                hi = m2;
            } else {
                lo = m1;
            }
        }
        return total(x, (lo + hi) / 2);
    }

    private double total(double x, double y) {
        double s = 0;
        for (int[] p : pts) {
            s += Math.hypot(p[0] - x, p[1] - y);
        }
        return s;
    }
}
