class Solution {
    public int[][] colorGrid(int n, int m, int[][] sources) {
        int[][] grid = new int[n][m];
        List<int[]> level = new ArrayList<>();
        for (int[] s : sources) {
            grid[s[0]][s[1]] = s[2];
            level.add(new int[] {s[0], s[1]});
        }
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        int[][] incoming = new int[n][m]; // largest colour reaching an uncoloured cell this level
        while (!level.isEmpty()) {
            List<int[]> next = new ArrayList<>();
            for (int[] cell : level) {
                int color = grid[cell[0]][cell[1]];
                for (int d = 0; d < 4; d++) {
                    int r = cell[0] + dr[d];
                    int c = cell[1] + dc[d];
                    if (r < 0 || r >= n || c < 0 || c >= m || grid[r][c] != 0) {
                        continue;
                    }
                    if (incoming[r][c] == 0) {
                        next.add(new int[] {r, c});
                    }
                    incoming[r][c] = Math.max(incoming[r][c], color);
                }
            }
            for (int[] cell : next) {
                grid[cell[0]][cell[1]] = incoming[cell[0]][cell[1]]; // colour only after the whole level
            }
            level = next;
        }
        return grid;
    }
}
