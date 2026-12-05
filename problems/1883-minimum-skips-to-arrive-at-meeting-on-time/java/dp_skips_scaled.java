class Solution {
    public int minSkips(int[] dist, int speed, int hoursBefore) {
        int n = dist.length;
        final long none = Long.MAX_VALUE / 4;
        long[] best = new long[n + 1]; // best[j]: earliest arrival (in 1/speed hours) using j skips
        Arrays.fill(best, none);
        best[0] = 0;
        for (int i = 0; i < n; i++) {
            long[] next = new long[n + 1];
            Arrays.fill(next, none);
            for (int j = 0; j <= i; j++) {
                if (best[j] == none) {
                    continue;
                }
                long arrive = best[j] + dist[i];
                // rest: wait for the next whole hour (not needed after the last road)
                long rested = i == n - 1 ? arrive : (arrive + speed - 1) / speed * speed;
                next[j] = Math.min(next[j], rested);
                next[j + 1] = Math.min(next[j + 1], arrive); // skip the rest
            }
            best = next;
        }
        for (int j = 0; j <= n; j++) {
            if (best[j] <= (long) hoursBefore * speed) {
                return j;
            }
        }
        return -1;
    }
}
