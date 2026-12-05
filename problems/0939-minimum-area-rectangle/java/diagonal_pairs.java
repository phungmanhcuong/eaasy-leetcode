class Solution {
    public int minAreaRect(int[][] points) {
        Set<Long> present = new HashSet<>();
        for (int[] p : points) {
            present.add(key(p[0], p[1]));
        }
        long best = Long.MAX_VALUE;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                int x1 = points[i][0];
                int y1 = points[i][1];
                int x2 = points[j][0];
                int y2 = points[j][1];
                if (x1 == x2 || y1 == y2) {
                    continue; // not a diagonal of an axis-parallel rectangle with positive area
                }
                if (present.contains(key(x1, y2)) && present.contains(key(x2, y1))) {
                    best = Math.min(best, (long) Math.abs(x1 - x2) * Math.abs(y1 - y2));
                }
            }
        }
        return best == Long.MAX_VALUE ? 0 : (int) best;
    }

    private long key(int x, int y) {
        return x * 40001L + y;
    }
}
