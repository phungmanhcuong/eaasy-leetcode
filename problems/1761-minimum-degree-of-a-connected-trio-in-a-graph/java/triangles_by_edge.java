class Solution {
    public int minTrioDegree(int n, int[][] edges) {
        boolean[][] linked = new boolean[n + 1][n + 1];
        int[] degree = new int[n + 1];
        for (int[] e : edges) {
            linked[e[0]][e[1]] = true;
            linked[e[1]][e[0]] = true;
            degree[e[0]]++;
            degree[e[1]]++;
        }
        int best = Integer.MAX_VALUE;
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            for (int w = 1; w <= n; w++) {
                if (linked[u][w] && linked[v][w]) { // u, v, w form a triangle
                    // each node's edges, minus the 2 that stay inside the trio
                    best = Math.min(best, degree[u] + degree[v] + degree[w] - 6);
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
