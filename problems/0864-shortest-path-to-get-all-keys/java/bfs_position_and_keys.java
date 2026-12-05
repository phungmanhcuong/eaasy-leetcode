class Solution {
    public int shortestPathAllKeys(String[] grid) {
        int m = grid.length;
        int n = grid[0].length();
        int startR = 0;
        int startC = 0;
        int all = 0; // bitmask of every key in the grid
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                char ch = grid[r].charAt(c);
                if (ch == '@') {
                    startR = r;
                    startC = c;
                } else if (ch >= 'a' && ch <= 'f') {
                    all |= 1 << (ch - 'a');
                }
            }
        }
        boolean[][][] seen = new boolean[m][n][all + 1];
        Deque<int[]> queue = new ArrayDeque<>(); // {row, column, keys}
        queue.add(new int[] {startR, startC, 0});
        seen[startR][startC][0] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int steps = 0; !queue.isEmpty(); steps++) {
            for (int i = queue.size(); i > 0; i--) {
                int[] cur = queue.poll();
                if (cur[2] == all) {
                    return steps;
                }
                for (int[] d : dirs) {
                    int r = cur[0] + d[0];
                    int c = cur[1] + d[1];
                    if (r < 0 || r >= m || c < 0 || c >= n) {
                        continue;
                    }
                    char ch = grid[r].charAt(c);
                    if (ch == '#') {
                        continue;
                    }
                    if (ch >= 'A' && ch <= 'F' && (cur[2] >> (ch - 'A') & 1) == 0) {
                        continue; // a lock without its key
                    }
                    int keys = cur[2];
                    if (ch >= 'a' && ch <= 'f') {
                        keys |= 1 << (ch - 'a'); // pick the key up
                    }
                    if (!seen[r][c][keys]) {
                        seen[r][c][keys] = true;
                        queue.add(new int[] {r, c, keys});
                    }
                }
            }
        }
        return -1;
    }
}
