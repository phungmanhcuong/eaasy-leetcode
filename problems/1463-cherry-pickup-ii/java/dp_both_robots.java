class Solution {
    public int cherryPickup(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] best = new int[cols][cols]; // best[a][b]: most cherries with robot 1 at column a, robot 2 at b
        for (int[] row : best) {
            Arrays.fill(row, -1); // -1: these positions cannot be reached
        }
        best[0][cols - 1] = grid[0][0] + (cols > 1 ? grid[0][cols - 1] : 0);
        for (int r = 1; r < rows; r++) {
            int[][] next = new int[cols][cols];
            for (int[] row : next) {
                Arrays.fill(row, -1);
            }
            for (int a = 0; a < cols; a++) {
                for (int b = 0; b < cols; b++) {
                    if (best[a][b] < 0) {
                        continue;
                    }
                    for (int da = -1; da <= 1; da++) {
                        for (int db = -1; db <= 1; db++) {
                            int na = a + da;
                            int nb = b + db;
                            if (na < 0 || na >= cols || nb < 0 || nb >= cols) {
                                continue;
                            }
                            int gain = grid[r][na] + (na == nb ? 0 : grid[r][nb]); // a shared cell counts once
                            next[na][nb] = Math.max(next[na][nb], best[a][b] + gain);
                        }
                    }
                }
            }
            best = next;
        }
        int answer = 0;
        for (int[] row : best) {
            for (int v : row) {
                answer = Math.max(answer, v);
            }
        }
        return answer;
    }
}
