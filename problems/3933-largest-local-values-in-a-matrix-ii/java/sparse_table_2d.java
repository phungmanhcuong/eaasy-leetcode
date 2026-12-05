class Solution {
    private int[][][][] st; // st[a][b][i][j] = max of rows i .. i + 2^a - 1, cols j .. j + 2^b - 1
    private int[] lg;

    public int countLocalMaximums(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        lg = new int[Math.max(n, m) + 1];
        for (int i = 2; i < lg.length; i++) {
            lg[i] = lg[i / 2] + 1;
        }
        int la = lg[n] + 1;
        int lb = lg[m] + 1;
        st = new int[la][lb][][];
        st[0][0] = matrix;
        for (int b = 1; b < lb; b++) {
            st[0][b] = new int[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j + (1 << b) <= m; j++) {
                    st[0][b][i][j] = Math.max(st[0][b - 1][i][j], st[0][b - 1][i][j + (1 << (b - 1))]);
                }
            }
        }
        for (int a = 1; a < la; a++) {
            for (int b = 0; b < lb; b++) {
                st[a][b] = new int[n][m];
                for (int i = 0; i + (1 << a) <= n; i++) {
                    for (int j = 0; j + (1 << b) <= m; j++) {
                        st[a][b][i][j] = Math.max(st[a - 1][b][i][j], st[a - 1][b][i + (1 << (a - 1))][j]);
                    }
                }
            }
        }
        int count = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                int x = matrix[r][c];
                if (x == 0) {
                    continue;
                }
                // the square of radius x without its corners = two overlapping rectangles
                int big = Math.max(
                        query(r - x, r + x, c - x + 1, c + x - 1, n, m),
                        query(r - x + 1, r + x - 1, c - x, c + x, n, m));
                if (big <= x) {
                    count++;
                }
            }
        }
        return count;
    }

    private int query(int r1, int r2, int c1, int c2, int n, int m) { // max over the rectangle, clipped; -1 if empty
        r1 = Math.max(r1, 0);
        c1 = Math.max(c1, 0);
        r2 = Math.min(r2, n - 1);
        c2 = Math.min(c2, m - 1);
        if (r1 > r2 || c1 > c2) {
            return -1;
        }
        int a = lg[r2 - r1 + 1];
        int b = lg[c2 - c1 + 1];
        int[][] t = st[a][b];
        int r3 = r2 - (1 << a) + 1;
        int c3 = c2 - (1 << b) + 1;
        return Math.max(Math.max(t[r1][c1], t[r3][c1]), Math.max(t[r1][c3], t[r3][c3]));
    }
}
