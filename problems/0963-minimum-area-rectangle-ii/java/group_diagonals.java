class Solution {
    public double minAreaFreeRect(int[][] points) {
        int n = points.length;
        // key: doubled midpoint and squared length of a segment -> the segments (as pairs of point indices)
        Map<String, List<int[]>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long dx = points[i][0] - points[j][0];
                long dy = points[i][1] - points[j][1];
                String key = (points[i][0] + points[j][0]) + "," + (points[i][1] + points[j][1]) + "," + (dx * dx + dy * dy);
                groups.computeIfAbsent(key, k -> new ArrayList<>()).add(new int[] {i, j});
            }
        }
        double best = Double.MAX_VALUE;
        for (List<int[]> segments : groups.values()) {
            for (int a = 0; a < segments.size(); a++) {
                for (int b = a + 1; b < segments.size(); b++) {
                    // diagonals p1-p2 and p3-p4: the sides at corner p1 lead to p3 and p4
                    int[] p1 = points[segments.get(a)[0]];
                    int[] p3 = points[segments.get(b)[0]];
                    int[] p4 = points[segments.get(b)[1]];
                    double area = Math.hypot(p1[0] - p3[0], p1[1] - p3[1]) * Math.hypot(p1[0] - p4[0], p1[1] - p4[1]);
                    best = Math.min(best, area);
                }
            }
        }
        return best == Double.MAX_VALUE ? 0 : best;
    }
}
