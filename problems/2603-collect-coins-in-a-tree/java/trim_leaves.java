class Solution {
    public int collectTheCoins(int[] coins, int[][] edges) {
        int n = coins.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] degree = new int[n];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
            degree[e[0]]++;
            degree[e[1]]++;
        }
        int edgesLeft = n - 1;
        boolean[] gone = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1 && coins[i] == 0) {
                queue.add(i);
            }
        }
        while (!queue.isEmpty()) { // remove leaves with no coin, again and again
            int v = queue.poll();
            gone[v] = true;
            edgesLeft--;
            for (int u : adj.get(v)) {
                if (!gone[u] && --degree[u] == 1 && coins[u] == 0) {
                    queue.add(u);
                }
            }
        }
        for (int round = 0; round < 2; round++) { // coins within 2 steps are collected from further in
            List<Integer> leaves = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (!gone[i] && degree[i] == 1) {
                    leaves.add(i);
                }
            }
            for (int v : leaves) {
                gone[v] = true;
                edgesLeft--;
                for (int u : adj.get(v)) {
                    if (!gone[u]) {
                        degree[u]--;
                    }
                }
            }
        }
        return Math.max(0, edgesLeft) * 2; // every remaining edge is walked there and back
    }
}
