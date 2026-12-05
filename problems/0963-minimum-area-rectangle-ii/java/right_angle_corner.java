class Solution {
    public double minAreaFreeRect(int[][] points) {
        int n = points.length;
        Set<Long> present = new HashSet<>();
        for (int[] p : points) {
            present.add(key(p[0], p[1]));
        }
        long best = Long.MAX_VALUE; // the area of a lattice rectangle is an integer: |cross product|
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == i) {
                    continue;
                }
                for (int k = j + 1; k < n; k++) {
                    if (k == i) {
                        continue;
                    }
                    long ax = points[j][0] - points[i][0];
                    long ay = points[j][1] - points[i][1];
                    long bx = points[k][0] - points[i][0];
                    long by = points[k][1] - points[i][1];
                    if (ax * bx + ay * by != 0) {
                        continue; // no right angle at corner i
                    }
                    // the fourth corner completes the parallelogram
                    if (present.contains(key(points[j][0] + (int) bx, points[j][1] + (int) by))) {
                        best = Math.min(best, Math.abs(ax * by - ay * bx));
                    }
                }
            }
        }
        return best == Long.MAX_VALUE ? 0 : best;
    }

    private long key(int x, int y) {
        return (x + 100000L) * 1000003L + (y + 100000L);
    }
}
