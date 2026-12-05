class Solution {
    public long minCost(int m, int n, int[][] penalty) {
        long[] dist = new long[2 * m * n]; // state = (cell * 2 + p), p = 1 when the next action is odd
        Arrays.fill(dist, Long.MAX_VALUE);
        int start = 0 * 2 + 1;
        dist[start] = 1; // entering (0, 0) costs 1
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[] {1, start});
        int[][] dirs = {{0, 1, 1}, {1, 0, 1}, {0, -1, 0}, {-1, 0, 0}}; // {dr, dc, 1 if right/down}
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            int state = (int) top[1];
            if (top[0] > dist[state]) {
                continue;
            }
            int cell = state / 2;
            int p = state % 2;
            int r = cell / n;
            int c = cell % n;
            if (r == m - 1 && c == n - 1) {
                return top[0];
            }
            int flip = 1 - p;
            relax(dist, pq, cell * 2 + flip, top[0] + penalty[r][c]); // wait
            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }
                long cost = (long) (nr + 1) * (nc + 1); // entrance cost
                if (d[2] != p) {
                    cost += penalty[r][c]; // odd actions go right/down, even ones left/up
                }
                relax(dist, pq, (nr * n + nc) * 2 + flip, top[0] + cost);
            }
        }
        return -1;
    }

    private void relax(long[] dist, PriorityQueue<long[]> pq, int s, long d) {
        if (d < dist[s]) {
            dist[s] = d;
            pq.add(new long[] {d, s});
        }
    }
}
