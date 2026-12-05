class Solution {
    public int maximalNetworkRank(int n, int[][] roads) {
        int[] degree = new int[n];
        boolean[][] linked = new boolean[n][n];
        for (int[] r : roads) {
            degree[r[0]]++;
            degree[r[1]]++;
            linked[r[0]][r[1]] = true;
            linked[r[1]][r[0]] = true;
        }
        int best = 0;
        for (int a = 0; a < n; a++) {
            for (int b = a + 1; b < n; b++) {
                // a road between the two cities belongs to both, but counts only once
                best = Math.max(best, degree[a] + degree[b] - (linked[a][b] ? 1 : 0));
            }
        }
        return best;
    }
}
