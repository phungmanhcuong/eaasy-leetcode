class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        final int inf = Integer.MAX_VALUE / 2;
        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, inf);
        }
        for (int u = 0; u < n; u++) {
            dist[u][u] = 0;
            for (int v : graph[u]) {
                dist[u][v] = 1;
            }
        }
        for (int k = 0; k < n; k++) { // Floyd-Warshall
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
        // best[mask][v]: shortest walk that has visited exactly the nodes in mask (as stops) and ends at v
        int[][] best = new int[1 << n][n];
        for (int[] row : best) {
            Arrays.fill(row, inf);
        }
        for (int v = 0; v < n; v++) {
            best[1 << v][v] = 0;
        }
        for (int mask = 1; mask < (1 << n); mask++) {
            for (int v = 0; v < n; v++) {
                if (best[mask][v] >= inf) {
                    continue;
                }
                for (int w = 0; w < n; w++) {
                    if ((mask >> w & 1) == 0) { // go to an unvisited stop along a shortest route
                        int next = mask | 1 << w;
                        best[next][w] = Math.min(best[next][w], best[mask][v] + dist[v][w]);
                    }
                }
            }
        }
        int res = inf;
        for (int v = 0; v < n; v++) {
            res = Math.min(res, best[(1 << n) - 1][v]);
        }
        return res;
    }
}
