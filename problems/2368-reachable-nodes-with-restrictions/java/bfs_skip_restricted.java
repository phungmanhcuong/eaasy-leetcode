class Solution {
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] blocked = new boolean[n];
        for (int r : restricted) {
            blocked[r] = true; // treat restricted nodes as already visited
        }
        blocked[0] = true;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        int count = 0;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            count++;
            for (int u : adj.get(v)) {
                if (!blocked[u]) {
                    blocked[u] = true;
                    queue.add(u);
                }
            }
        }
        return count;
    }
}
