class Solution {
    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        List<List<int[]>> out = new ArrayList<>();
        int[] indeg = new int[n];
        for (int i = 0; i < n; i++) {
            out.add(new ArrayList<>());
        }
        int hi = 0;
        for (int[] e : edges) {
            out.get(e[0]).add(new int[] {e[1], e[2]});
            indeg[e[1]]++;
            hi = Math.max(hi, e[2]);
        }
        int[] topo = new int[n]; // a topological order of the DAG
        int len = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        for (int v = 0; v < n; v++) {
            if (indeg[v] == 0) {
                queue.add(v);
            }
        }
        while (!queue.isEmpty()) {
            int v = queue.poll();
            topo[len++] = v;
            for (int[] e : out.get(v)) {
                if (--indeg[e[0]] == 0) {
                    queue.add(e[0]);
                }
            }
        }
        if (!reachable(topo, out, online, k, 0)) {
            return -1;
        }
        int lo = 0;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (reachable(topo, out, online, k, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Cheapest path 0 -> n-1 using only edges costing at least x, through online nodes: at most k? */
    private boolean reachable(int[] topo, List<List<int[]>> out, boolean[] online, long k, int x) {
        int n = online.length;
        long[] cost = new long[n];
        Arrays.fill(cost, Long.MAX_VALUE);
        cost[0] = 0;
        for (int v : topo) {
            if (cost[v] == Long.MAX_VALUE || !online[v]) {
                continue;
            }
            for (int[] e : out.get(v)) {
                if (e[1] >= x && online[e[0]] && cost[v] + e[1] < cost[e[0]]) {
                    cost[e[0]] = cost[v] + e[1];
                }
            }
        }
        return cost[n - 1] <= k;
    }
}
