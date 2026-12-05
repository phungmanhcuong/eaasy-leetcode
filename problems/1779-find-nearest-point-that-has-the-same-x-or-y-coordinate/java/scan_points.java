class Solution {
    public int nearestValidPoint(int x, int y, int[][] points) {
        int best = -1;
        int bestDist = Integer.MAX_VALUE;
        for (int i = 0; i < points.length; i++) {
            int[] p = points[i];
            if (p[0] == x || p[1] == y) { // valid: same x or same y
                int d = Math.abs(p[0] - x) + Math.abs(p[1] - y);
                if (d < bestDist) { // strictly smaller keeps the lowest index on ties
                    bestDist = d;
                    best = i;
                }
            }
        }
        return best;
    }
}
