class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int cutOffTree(List<List<Integer>> forest) {
        int m = forest.size();
        int n = forest.get(0).size();
        int[][] grid = new int[m][n];
        List<int[]> trees = new ArrayList<>(); // {height, row, column}
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                grid[r][c] = forest.get(r).get(c);
                if (grid[r][c] > 1) {
                    trees.add(new int[] {grid[r][c], r, c});
                }
            }
        }
        trees.sort((a, b) -> Integer.compare(a[0], b[0])); // the order of cutting is forced
        int total = 0;
        int r = 0;
        int c = 0;
        for (int[] tree : trees) {
            int steps = distance(grid, r, c, tree[1], tree[2]);
            if (steps < 0) {
                return -1;
            }
            total += steps;
            r = tree[1];
            c = tree[2];
        }
        return total;
    }

    /** Fewest steps between two cells through non-zero cells; -1 if unreachable. */
    private int distance(int[][] grid, int sr, int sc, int tr, int tc) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {sr, sc});
        seen[sr][sc] = true;
        for (int steps = 0; !queue.isEmpty(); steps++) {
            for (int i = queue.size(); i > 0; i--) {
                int[] cur = queue.poll();
                if (cur[0] == tr && cur[1] == tc) {
                    return steps;
                }
                for (int[] d : DIRS) {
                    int nr = cur[0] + d[0];
                    int nc = cur[1] + d[1];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && !seen[nr][nc] && grid[nr][nc] != 0) {
                        seen[nr][nc] = true;
                        queue.add(new int[] {nr, nc});
                    }
                }
            }
        }
        return -1;
    }
}
