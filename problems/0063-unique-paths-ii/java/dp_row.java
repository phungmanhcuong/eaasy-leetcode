class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid[0].length;
        int[] ways = new int[n]; // ways[c]: paths to column c of the current row
        ways[0] = 1; // one way to stand on the start (cleared below if it is blocked)
        for (int[] row : obstacleGrid) {
            for (int c = 0; c < n; c++) {
                if (row[c] == 1) {
                    ways[c] = 0; // no path ends on an obstacle
                } else if (c > 0) {
                    ways[c] += ways[c - 1]; // from above (old value) + from the left
                }
            }
        }
        return ways[n - 1];
    }
}
