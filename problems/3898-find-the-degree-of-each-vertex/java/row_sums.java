class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        int[] deg = new int[n];
        for (int i = 0; i < n; i++) {
            for (int v : matrix[i]) {
                deg[i] += v; // one per edge touching i
            }
        }
        return deg;
    }
}
