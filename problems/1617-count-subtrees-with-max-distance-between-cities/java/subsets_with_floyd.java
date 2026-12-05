class Solution {
    public int[] countSubgraphsForEachDiameter(int n, int[][] edges) {
        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, 1000);
        }
        for (int i = 0; i < n; i++) {
            dist[i][i] = 0;
        }
        for (int[] e : edges) {
            dist[e[0] - 1][e[1] - 1] = 1;
            dist[e[1] - 1][e[0] - 1] = 1;
        }
        for (int k = 0; k < n; k++) { // Floyd-Warshall: shortest distances between all pairs
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
        int[] res = new int[n - 1];
        for (int mask = 1; mask < (1 << n); mask++) {
            int size = Integer.bitCount(mask);
            if (size < 2) {
                continue;
            }
            int inside = 0; // edges with both ends in the subset
            for (int[] e : edges) {
                if ((mask >> (e[0] - 1) & 1) == 1 && (mask >> (e[1] - 1) & 1) == 1) {
                    inside++;
                }
            }
            if (inside != size - 1) {
                continue; // in a tree, a connected subset has exactly size - 1 edges
            }
            int diameter = 0;
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 0) {
                    continue;
                }
                for (int j = i + 1; j < n; j++) {
                    if ((mask >> j & 1) == 1) {
                        diameter = Math.max(diameter, dist[i][j]); // the path stays inside the subtree
                    }
                }
            }
            res[diameter - 1]++;
        }
        return res;
    }
}
