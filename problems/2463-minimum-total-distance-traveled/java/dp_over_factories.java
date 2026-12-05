class Solution {
    public long minimumTotalDistance(List<Integer> robot, int[][] factory) {
        int n = robot.size();
        int[] r = new int[n];
        for (int i = 0; i < n; i++) {
            r[i] = robot.get(i);
        }
        Arrays.sort(r);
        int[][] f = factory.clone();
        Arrays.sort(f, (a, b) -> Integer.compare(a[0], b[0]));
        final long inf = Long.MAX_VALUE / 4;
        long[] best = new long[n + 1]; // best[i]: least distance for the first i robots
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int[] fac : f) {
            long[] next = best.clone(); // this factory fixes nobody
            for (int i = 1; i <= n; i++) {
                long walk = 0;
                for (int t = 1; t <= fac[1] && t <= i; t++) { // it fixes robots i - t .. i - 1
                    walk += Math.abs((long) r[i - t] - fac[0]);
                    if (best[i - t] < inf) {
                        next[i] = Math.min(next[i], best[i - t] + walk);
                    }
                }
            }
            best = next;
        }
        return best[n];
    }
}
