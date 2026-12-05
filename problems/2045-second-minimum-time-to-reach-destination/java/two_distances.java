class Solution {
    public int secondMinimum(int n, int[][] edges, int time, int change) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] first = new int[n + 1]; // fewest edges to each node
        int[] second = new int[n + 1]; // the next larger number of edges
        Arrays.fill(first, Integer.MAX_VALUE);
        Arrays.fill(second, Integer.MAX_VALUE);
        first[1] = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {1, 0});
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int u : adj.get(cur[0])) {
                int d = cur[1] + 1;
                if (d < first[u]) {
                    first[u] = d;
                    queue.add(new int[] {u, d});
                } else if (d > first[u] && d < second[u]) { // strictly more than the shortest
                    second[u] = d;
                    queue.add(new int[] {u, d});
                }
            }
        }
        int t = 0;
        for (int i = 0; i < second[n]; i++) { // walk that many edges
            if ((t / change) % 2 == 1) {
                t = (t / change + 1) * change; // red: wait for green
            }
            t += time;
        }
        return t;
    }
}
