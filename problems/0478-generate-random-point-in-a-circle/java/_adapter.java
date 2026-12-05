class Adapter {
    /**
     * args: [radius, x_center, y_center]. Draws 40,000 points; "uniform" when all are inside the circle, a quarter
     * of them lies within half the radius (area argument), and the four quadrants are equally populated.
     */
    static Object run(List<Object> args) {
        double r = ((Number) args.get(0)).doubleValue();
        double cx = ((Number) args.get(1)).doubleValue();
        double cy = ((Number) args.get(2)).doubleValue();
        Solution sol = new Solution(r, cx, cy);
        int n = 40000;
        int inner = 0;
        int[] quadrant = new int[4];
        for (int i = 0; i < n; i++) {
            double[] p = sol.randPoint();
            if (p == null || p.length != 2) {
                return "randPoint must return two coordinates";
            }
            double dx = p[0] - cx;
            double dy = p[1] - cy;
            double d2 = dx * dx + dy * dy;
            if (d2 > r * r * (1 + 1e-9)) {
                return "a point outside the circle was returned";
            }
            if (d2 <= r * r / 4) {
                inner++;
            }
            quadrant[(dx >= 0 ? 0 : 1) + (dy >= 0 ? 0 : 2)]++;
        }
        double innerShare = (double) inner / n;
        if (Math.abs(innerShare - 0.25) > 0.02) {
            return "not uniform: share of points within half the radius is " + innerShare + ", expected 0.25";
        }
        for (int q : quadrant) {
            if (Math.abs((double) q / n - 0.25) > 0.02) {
                return "not uniform: a quadrant holds a share of " + (double) q / n;
            }
        }
        return "uniform";
    }
}
