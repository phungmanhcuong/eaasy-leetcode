class Solution {
    private int rows;
    private int cols;
    private int[][] grid;
    private int full;
    private final Map<Long, Integer> memo = new HashMap<>();

    public int uniquePathsIII(int[][] grid) {
        this.grid = grid;
        rows = grid.length;
        cols = grid[0].length;
        full = 0; // the set of all non-obstacle cells
        int start = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != -1) {
                    full |= 1 << (r * cols + c);
                }
                if (grid[r][c] == 1) {
                    start = r * cols + c;
                }
            }
        }
        return count(start, 1 << start);
    }

    /** Ways to finish from `cell` when the cells in `visited` (including `cell`) are already on the path. */
    private int count(int cell, int visited) {
        int r = cell / cols;
        int c = cell % cols;
        if (grid[r][c] == 2) {
            return visited == full ? 1 : 0;
        }
        long key = (long) visited * 32 + cell;
        Integer cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        int total = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || grid[nr][nc] == -1) {
                continue;
            }
            int bit = 1 << (nr * cols + nc);
            if ((visited & bit) == 0) {
                total += count(nr * cols + nc, visited | bit);
            }
        }
        memo.put(key, total);
        return total;
    }
}
