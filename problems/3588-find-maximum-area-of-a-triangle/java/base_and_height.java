class Solution {
    public long maxArea(int[][] coords) {
        long best = Math.max(bestWithFlatSide(coords, 0), bestWithFlatSide(coords, 1));
        return best == 0 ? -1 : best;
    }

    /** Twice the largest area with a side parallel to one axis (axis 1: the side lies on a line y = const). */
    private long bestWithFlatSide(int[][] pts, int axis) {
        int along = axis; // coordinate that is the same on the side
        int across = 1 - axis; // coordinate that runs along the side
        Map<Integer, int[]> span = new HashMap<>(); // line -> {smallest, largest} position on it
        long lowLine = Long.MAX_VALUE;
        long highLine = Long.MIN_VALUE;
        for (int[] p : pts) {
            int line = p[along];
            int pos = p[across];
            span.merge(line, new int[] {pos, pos}, (a, b) -> new int[] {Math.min(a[0], b[0]), Math.max(a[1], b[1])});
            lowLine = Math.min(lowLine, line);
            highLine = Math.max(highLine, line);
        }
        long best = 0;
        for (Map.Entry<Integer, int[]> e : span.entrySet()) {
            long base = e.getValue()[1] - e.getValue()[0];
            long height = Math.max(e.getKey() - lowLine, highLine - e.getKey()); // the farthest point from this line
            best = Math.max(best, base * height);
        }
        return best;
    }
}
