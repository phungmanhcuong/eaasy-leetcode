class Solution {
    public int maxConsistentColumns(int[][] grid, int limit) {
        int m = grid.length;
        int n = grid[0].length;
        int[] best = new int[n]; // longest good choice of columns ending with column b
        int answer = 0;
        for (int b = 0; b < n; b++) {
            best[b] = 1;
            for (int a = 0; a < b; a++) {
                if (best[a] + 1 <= best[b]) {
                    continue; // cannot improve
                }
                boolean fits = true;
                for (int i = 0; i < m && fits; i++) {
                    fits = Math.abs(grid[i][b] - grid[i][a]) <= limit; // every row must be close
                }
                if (fits) {
                    best[b] = best[a] + 1;
                }
            }
            answer = Math.max(answer, best[b]);
        }
        return answer;
    }
}
