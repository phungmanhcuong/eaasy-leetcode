class Solution {
    public int minimumDistance(int[][] points) {
        int n = points.length;
        int[] cand = new int[4]; // the points with the largest/smallest x + y and x - y
        for (int i = 0; i < n; i++) {
            if (s(points[i]) > s(points[cand[0]])) {
                cand[0] = i;
            }
            if (s(points[i]) < s(points[cand[1]])) {
                cand[1] = i;
            }
            if (d(points[i]) > d(points[cand[2]])) {
                cand[2] = i;
            }
            if (d(points[i]) < d(points[cand[3]])) {
                cand[3] = i;
            }
        }
        int best = Integer.MAX_VALUE;
        for (int skip : cand) {
            best = Math.min(best, widest(points, skip));
        }
        return best;
    }

    /** Largest Manhattan distance among all points except one. */
    private int widest(int[][] p, int skip) {
        int maxS = Integer.MIN_VALUE;
        int minS = Integer.MAX_VALUE;
        int maxD = Integer.MIN_VALUE;
        int minD = Integer.MAX_VALUE;
        for (int i = 0; i < p.length; i++) {
            if (i == skip) {
                continue;
            }
            maxS = Math.max(maxS, s(p[i]));
            minS = Math.min(minS, s(p[i]));
            maxD = Math.max(maxD, d(p[i]));
            minD = Math.min(minD, d(p[i]));
        }
        return Math.max(maxS - minS, maxD - minD);
    }

    private int s(int[] q) {
        return q[0] + q[1];
    }

    private int d(int[] q) {
        return q[0] - q[1];
    }
}
