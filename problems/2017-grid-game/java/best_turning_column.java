class Solution {
    public long gridGame(int[][] grid) {
        int n = grid[0].length;
        long topLeft = 0; // what remains on the top row to the right of the turn
        for (int c = 0; c < n; c++) {
            topLeft += grid[0][c];
        }
        long bottomLeft = 0; // what remains on the bottom row to the left of the turn
        long best = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            topLeft -= grid[0][i]; // robot 1 takes the top row up to i, then the bottom row from i
            best = Math.min(best, Math.max(topLeft, bottomLeft)); // robot 2 takes the better leftover
            bottomLeft += grid[1][i];
        }
        return best;
    }
}
