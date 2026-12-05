class Solution {
    public int uniquePaths(int m, int n) {
        int[] ways = new int[n]; // ways[c]: paths to the cell in column c of the current row
        Arrays.fill(ways, 1); // first row: only "right, right, ..."
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                ways[c] += ways[c - 1]; // from above (old ways[c]) + from the left (new ways[c - 1])
            }
        }
        return ways[n - 1];
    }
}
