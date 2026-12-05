class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        int full = (1 << n) - 1;
        boolean[][] seen = new boolean[n][1 << n];
        Deque<int[]> queue = new ArrayDeque<>(); // {node, mask of visited nodes}
        for (int v = 0; v < n; v++) { // the walk may start anywhere
            queue.add(new int[] {v, 1 << v});
            seen[v][1 << v] = true;
        }
        for (int steps = 0; !queue.isEmpty(); steps++) {
            for (int i = queue.size(); i > 0; i--) {
                int[] cur = queue.poll();
                if (cur[1] == full) {
                    return steps;
                }
                for (int next : graph[cur[0]]) {
                    int mask = cur[1] | 1 << next;
                    if (!seen[next][mask]) { // the same node may be revisited, but not with the same visited set
                        seen[next][mask] = true;
                        queue.add(new int[] {next, mask});
                    }
                }
            }
        }
        return -1;
    }
}
