class Solution {
    public int kthLargestValue(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] px = new int[m + 1][n + 1]; // px[i][j]: XOR of the rectangle rows 0..i-1, columns 0..j-1
        int[] all = new int[m * n];
        int t = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                // the overlap px[i-1][j-1] is counted twice and cancels out, so XOR it back in
                px[i][j] = px[i - 1][j] ^ px[i][j - 1] ^ px[i - 1][j - 1] ^ matrix[i - 1][j - 1];
                all[t++] = px[i][j];
            }
        }
        Arrays.sort(all);
        return all[all.length - k];
    }
}
