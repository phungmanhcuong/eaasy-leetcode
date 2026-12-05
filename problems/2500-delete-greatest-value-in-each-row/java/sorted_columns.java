class Solution {
    public int deleteGreatestValue(int[][] grid) {
        int[][] g = new int[grid.length][];
        for (int r = 0; r < grid.length; r++) {
            g[r] = grid[r].clone();
            Arrays.sort(g[r]); // round k removes the k-th largest of each row
        }
        int total = 0;
        for (int c = 0; c < g[0].length; c++) {
            int best = 0;
            for (int[] row : g) {
                best = Math.max(best, row[c]);
            }
            total += best; // the largest removed in this round
        }
        return total;
    }
}
