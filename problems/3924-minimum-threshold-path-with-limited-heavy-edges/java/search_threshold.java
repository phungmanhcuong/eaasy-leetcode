class Solution {
    public int minimumThreshold(int n, int[][] edges, int source, int target, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        TreeSet<Integer> cand = new TreeSet<>();
        cand.add(0);
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
            cand.add(e[2]);
        }
        Integer[] values = cand.toArray(new Integer[0]); // possible answers, increasing
        if (heavyNeeded(adj, n, source, target, values[values.length - 1]) > k) {
            return -1; // even with every edge light there is no path
        }
        int lo = 0;
        int hi = values.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (heavyNeeded(adj, n, source, target, values[mid]) <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return values[lo];
    }

    /** Fewest heavy edges on a path from s to t (0-1 BFS); a large number if unreachable. */
    private int heavyNeeded(List<List<int[]>> adj, int n, int s, int t, int threshold) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;
        Deque<Integer> dq = new ArrayDeque<>();
        dq.add(s);
        while (!dq.isEmpty()) {
            int v = dq.pollFirst();
            for (int[] e : adj.get(v)) {
                int w = e[1] > threshold ? 1 : 0; // heavy edges cost 1
                if (dist[v] + w < dist[e[0]]) {
                    dist[e[0]] = dist[v] + w;
                    if (w == 0) {
                        dq.addFirst(e[0]);
                    } else {
                        dq.addLast(e[0]);
                    }
                }
            }
        }
        return dist[t];
    }
}
