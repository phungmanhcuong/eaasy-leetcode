class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[] best = matrix[0].clone(); // best[c]: cheapest falling path that ends in column c of the current row
        for (int r = 1; r < n; r++) {
            int[] next = new int[n];
            for (int c = 0; c < n; c++) {
                int above = best[c];
                if (c > 0) {
                    above = Math.min(above, best[c - 1]);
                }
                if (c + 1 < n) {
                    above = Math.min(above, best[c + 1]);
                }
                next[c] = matrix[r][c] + above;
            }
            best = next;
        }
        int answer = best[0];
        for (int v : best) {
            answer = Math.min(answer, v);
        }
        return answer;
    }
}
