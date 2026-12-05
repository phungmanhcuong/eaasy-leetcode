class Solution {
    public int numSubmat(int[][] mat) {
        int n = mat[0].length;
        int[] height = new int[n]; // ones going straight up from this row in each column
        int total = 0;
        for (int[] row : mat) {
            for (int c = 0; c < n; c++) {
                height[c] = row[c] == 1 ? height[c] + 1 : 0;
            }
            for (int c = 0; c < n; c++) { // rectangles whose bottom-right corner is (this row, c)
                int lowest = Integer.MAX_VALUE;
                for (int left = c; left >= 0 && height[left] > 0; left--) {
                    lowest = Math.min(lowest, height[left]);
                    total += lowest; // columns left..c: one rectangle for each possible height 1..lowest
                }
            }
        }
        return total;
    }
}
