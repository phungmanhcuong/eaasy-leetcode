class Solution {
    public int[][] imageSmoother(int[][] img) {
        int m = img.length;
        int n = img[0].length;
        int[][] res = new int[m][n]; // a separate output: the averages must use the original values
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int sum = 0;
                int count = 0;
                for (int i = Math.max(0, r - 1); i <= Math.min(m - 1, r + 1); i++) {
                    for (int j = Math.max(0, c - 1); j <= Math.min(n - 1, c + 1); j++) {
                        sum += img[i][j];
                        count++;
                    }
                }
                res[r][c] = sum / count;
            }
        }
        return res;
    }
}
