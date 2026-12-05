class Solution {
    public int numPoints(int[][] darts, int r) {
        int n = darts.length;
        int best = 1; // a circle around any single dart
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double dx = darts[j][0] - darts[i][0];
                double dy = darts[j][1] - darts[i][1];
                double d2 = dx * dx + dy * dy;
                if (d2 > 4.0 * r * r || d2 == 0) {
                    continue; // too far apart for one circle, or the same point
                }
                double mx = (darts[i][0] + darts[j][0]) / 2.0;
                double my = (darts[i][1] + darts[j][1]) / 2.0;
                double h = Math.sqrt(r * r - d2 / 4); // distance from the midpoint to each centre
                double d = Math.sqrt(d2);
                for (int sign = -1; sign <= 1; sign += 2) { // the two centres, on either side of the pair
                    double cx = mx - sign * h * dy / d;
                    double cy = my + sign * h * dx / d;
                    int inside = 0;
                    for (int[] p : darts) {
                        double ex = p[0] - cx;
                        double ey = p[1] - cy;
                        if (ex * ex + ey * ey <= r * r + 1e-7) { // small tolerance for rounding
                            inside++;
                        }
                    }
                    best = Math.max(best, inside);
                }
            }
        }
        return best;
    }
}
