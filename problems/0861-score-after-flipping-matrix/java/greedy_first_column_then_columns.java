class Solution {
    public int matrixScore(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int score = m << (n - 1); // after the row flips the leading bit of every row is 1
        for (int c = 1; c < n; c++) {
            int ones = 0;
            for (int r = 0; r < m; r++) {
                // the row was flipped iff its first bit was 0: the bit seen now is grid[r][c] XOR that flip
                if (grid[r][c] == grid[r][0]) {
                    ones++;
                }
            }
            ones = Math.max(ones, m - ones); // flip the column if zeros are in the majority
            score += ones << (n - 1 - c);
        }
        return score;
    }
}
