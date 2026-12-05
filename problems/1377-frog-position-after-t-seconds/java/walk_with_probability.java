class Solution {
    public double frogPosition(int n, int[][] edges, int t, int target) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] seen = new boolean[n + 1];
        Deque<Object[]> queue = new ArrayDeque<>(); // {vertex, time, probability}
        queue.add(new Object[] {1, 0, 1.0});
        seen[1] = true;
        while (!queue.isEmpty()) {
            Object[] s = queue.poll();
            int v = (int) s[0];
            int time = (int) s[1];
            double p = (double) s[2];
            int choices = 0; // unvisited neighbours (the frog never goes back)
            for (int u : adj.get(v)) {
                if (!seen[u]) {
                    choices++;
                }
            }
            if (v == target) {
                // the frog must be on the target at time t: it arrives exactly then, or it is stuck there
                return time == t || (time < t && choices == 0) ? p : 0.0;
            }
            if (time == t) {
                continue;
            }
            for (int u : adj.get(v)) {
                if (!seen[u]) {
                    seen[u] = true;
                    queue.add(new Object[] {u, time + 1, p / choices});
                }
            }
        }
        return 0.0;
    }
}
