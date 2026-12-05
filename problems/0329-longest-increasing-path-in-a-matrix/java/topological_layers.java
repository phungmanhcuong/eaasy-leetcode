class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] smaller = new int[m][n]; // number of strictly smaller neighbours (incoming edges)
        Deque<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && matrix[nr][nc] < matrix[r][c]) {
                        smaller[r][c]++;
                    }
                }
                if (smaller[r][c] == 0) {
                    queue.add(new int[] {r, c}); // a local minimum: a path can only start here
                }
            }
        }
        int layers = 0;
        while (!queue.isEmpty()) {
            layers++;
            for (int size = queue.size(); size > 0; size--) {
                int[] cell = queue.poll();
                for (int d = 0; d < 4; d++) {
                    int nr = cell[0] + dr[d];
                    int nc = cell[1] + dc[d];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && matrix[nr][nc] > matrix[cell[0]][cell[1]]
                            && --smaller[nr][nc] == 0) {
                        queue.add(new int[] {nr, nc}); // all its smaller neighbours are done
                    }
                }
            }
        }
        return layers;
    }
}
