class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int total = m * n;
        Integer[][] res = new Integer[m][n];
        for (int p = 0; p < total; p++) {
            int q = (p + k) % total; // where the value at position p ends up
            res[q / n][q % n] = grid[p / n][p % n];
        }
        List<List<Integer>> out = new ArrayList<>();
        for (Integer[] row : res) {
            out.add(Arrays.asList(row));
        }
        return out;
    }
}
