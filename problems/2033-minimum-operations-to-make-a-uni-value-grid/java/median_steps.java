class Solution {
    public int minOperations(int[][] grid, int x) {
        int m = grid.length;
        int n = grid[0].length;
        int[] values = new int[m * n];
        int k = 0;
        for (int[] row : grid) {
            for (int v : row) {
                if ((v - grid[0][0]) % x != 0) {
                    return -1; // steps of x can never make these two equal
                }
                values[k++] = v;
            }
        }
        Arrays.sort(values);
        int median = values[values.length / 2]; // the meeting value with the fewest total steps
        int ops = 0;
        for (int v : values) {
            ops += Math.abs(v - median) / x;
        }
        return ops;
    }
}
