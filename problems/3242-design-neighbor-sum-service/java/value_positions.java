class NeighborSum {
    private final int[][] grid;
    private final int[][] where; // where[value] = {row, column}

    public NeighborSum(int[][] grid) {
        this.grid = grid;
        int n = grid.length;
        where = new int[n * n][];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                where[grid[i][j]] = new int[] {i, j};
            }
        }
    }

    public int adjacentSum(int value) {
        return sum(value, new int[][] {{-1, 0}, {1, 0}, {0, -1}, {0, 1}});
    }

    public int diagonalSum(int value) {
        return sum(value, new int[][] {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}});
    }

    private int sum(int value, int[][] dirs) {
        int n = grid.length;
        int r = where[value][0];
        int c = where[value][1];
        int total = 0;
        for (int[] d : dirs) {
            int i = r + d[0];
            int j = c + d[1];
            if (i >= 0 && j >= 0 && i < n && j < n) { // only neighbours inside the grid
                total += grid[i][j];
            }
        }
        return total;
    }
}
