class Solution {
    public int[] getBiggestThree(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        TreeSet<Integer> top = new TreeSet<>(); // the three largest different sums
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                keep(top, grid[r][c]); // a rhombus of size 0 is a single cell
                for (int k = 1; r - k >= 0 && r + k < m && c - k >= 0 && c + k < n; k++) {
                    int sum = 0;
                    for (int i = 0; i < k; i++) { // walk the four sides from the corners
                        sum += grid[r - k + i][c + i]; // top corner toward the right corner
                        sum += grid[r + i][c + k - i]; // right corner toward the bottom corner
                        sum += grid[r + k - i][c - i]; // bottom corner toward the left corner
                        sum += grid[r - i][c - k + i]; // left corner toward the top corner
                    }
                    keep(top, sum);
                }
            }
        }
        int[] res = new int[top.size()];
        int i = 0;
        for (int v : top.descendingSet()) {
            res[i++] = v;
        }
        return res;
    }

    private void keep(TreeSet<Integer> top, int v) {
        top.add(v);
        if (top.size() > 3) {
            top.pollFirst(); // drop the smallest
        }
    }
}
