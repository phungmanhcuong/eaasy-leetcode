class Adapter {
    /**
     * args: [rectangles]. "uniform" when every picked point lies in a rectangle and every rectangle is hit in
     * proportion to its number of integer points; with at most 16 points in total, every single point is checked.
     */
    static Object run(List<Object> args) {
        List<?> list = (List<?>) args.get(0);
        int k = list.size();
        int[][] rects = new int[k][4];
        long total = 0;
        long[] points = new long[k];
        for (int i = 0; i < k; i++) {
            List<?> r = (List<?>) list.get(i);
            for (int j = 0; j < 4; j++) {
                rects[i][j] = ((Number) r.get(j)).intValue();
            }
            points[i] = (long) (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
            total += points[i];
        }
        int[][] given = new int[k][];
        for (int i = 0; i < k; i++) {
            given[i] = rects[i].clone();
        }
        Solution sol = new Solution(rects);
        boolean perPoint = total <= 16;
        int n = (int) (perPoint ? 10000 * total : 120000);
        int[] hits = new int[k];
        Map<Long, Integer> pointHits = new HashMap<>();
        for (int t = 0; t < n; t++) {
            int[] p = sol.pick();
            int owner = -1;
            for (int i = 0; i < k; i++) {
                if (p[0] >= given[i][0] && p[0] <= given[i][2] && p[1] >= given[i][1] && p[1] <= given[i][3]) {
                    owner = i;
                }
            }
            if (owner < 0) {
                return "pick returned a point outside every rectangle: " + Arrays.toString(p);
            }
            hits[owner]++;
            if (perPoint) {
                pointHits.merge(p[0] * 4000000007L + p[1], 1, Integer::sum);
            }
        }
        for (int i = 0; i < k; i++) {
            double expected = (double) n * points[i] / total;
            if (hits[i] < expected * 0.93 || hits[i] > expected * 1.07) {
                return "not proportional: rectangle " + i + " hit " + hits[i] + " times, expected about " + (long) expected;
            }
        }
        if (perPoint) {
            if (pointHits.size() != total) {
                return "only " + pointHits.size() + " of " + total + " points were ever picked";
            }
            for (int c : pointHits.values()) {
                if (c < 9300 || c > 10700) {
                    return "not uniform: a point was picked " + c + " times, expected about 10000";
                }
            }
        }
        return "uniform";
    }
}
