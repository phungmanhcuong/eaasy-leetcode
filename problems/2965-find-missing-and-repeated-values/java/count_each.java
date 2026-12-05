class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int[] count = new int[n * n + 1];
        for (int[] row : grid) {
            for (int v : row) {
                count[v]++;
            }
        }
        int repeated = 0;
        int missing = 0;
        for (int v = 1; v <= n * n; v++) {
            if (count[v] == 2) {
                repeated = v;
            } else if (count[v] == 0) {
                missing = v;
            }
        }
        return new int[] {repeated, missing};
    }
}
