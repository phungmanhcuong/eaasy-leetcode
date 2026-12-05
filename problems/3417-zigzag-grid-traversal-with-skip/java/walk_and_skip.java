class Solution {
    public List<Integer> zigzagTraversal(int[][] grid) {
        List<Integer> res = new ArrayList<>();
        int step = 0; // position in the walk
        for (int i = 0; i < grid.length; i++) {
            int n = grid[i].length;
            for (int k = 0; k < n; k++) {
                int j = i % 2 == 0 ? k : n - 1 - k; // odd rows go right to left
                if (step % 2 == 0) {
                    res.add(grid[i][j]); // keep every second cell
                }
                step++;
            }
        }
        return res;
    }
}
