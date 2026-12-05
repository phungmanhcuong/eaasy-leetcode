class Solution {
    public int[][] sortMatrix(int[][] grid) {
        int n = grid.length;
        for (int d = -(n - 1); d <= n - 1; d++) { // d = i - j names the diagonal
            List<Integer> vals = new ArrayList<>();
            for (int i = Math.max(0, d); i < n && i - d < n; i++) {
                vals.add(grid[i][i - d]);
            }
            if (d >= 0) {
                vals.sort(Collections.reverseOrder()); // bottom-left part: largest first
            } else {
                Collections.sort(vals); // top-right part: smallest first
            }
            int k = 0;
            for (int i = Math.max(0, d); i < n && i - d < n; i++) {
                grid[i][i - d] = vals.get(k++);
            }
        }
        return grid;
    }
}
