class Solution {
    private List<List<int[]>> adj;
    private int[] values;
    private int[] visits; // how many times each node is on the current walk
    private int best;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        int n = values.length;
        this.values = values;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        visits = new int[n];
        visits[0] = 1;
        best = 0;
        dfs(0, maxTime, values[0]);
        return best;
    }

    private void dfs(int v, int timeLeft, int quality) {
        if (v == 0) {
            best = Math.max(best, quality); // a valid walk can end here
        }
        for (int[] e : adj.get(v)) {
            int u = e[0];
            if (e[1] > timeLeft) {
                continue;
            }
            visits[u]++;
            dfs(u, timeLeft - e[1], quality + (visits[u] == 1 ? values[u] : 0)); // a value counts once
            visits[u]--;
        }
    }
}
