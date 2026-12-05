class Solution {
    private List<List<Integer>> adj;
    private int[] parent;

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        parent = new int[n];
        int a = farthest(0, n); // one end of a longest path
        int b = farthest(a, n); // the other end; parent[] now leads from b back to a
        List<Integer> path = new ArrayList<>();
        for (int v = b; v != -1; v = parent[v]) {
            path.add(v);
        }
        int len = path.size();
        if (len % 2 == 1) {
            return List.of(path.get(len / 2));
        }
        return List.of(path.get(len / 2 - 1), path.get(len / 2));
    }

    /** Breadth-first search from start; returns the last node reached and fills parent[]. */
    private int farthest(int start, int n) {
        Arrays.fill(parent, -2); // -2: not visited
        parent[start] = -1;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        int last = start;
        while (!queue.isEmpty()) {
            last = queue.poll();
            for (int u : adj.get(last)) {
                if (parent[u] == -2) {
                    parent[u] = last;
                    queue.add(u);
                }
            }
        }
        return last;
    }
}
