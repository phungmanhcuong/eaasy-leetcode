class Solution {
    public int countCells(char[][] grid, String pattern) {
        int m = grid.length;
        int n = grid[0].length;
        StringBuilder rows = new StringBuilder(); // row by row
        StringBuilder cols = new StringBuilder(); // column by column
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                rows.append(grid[i][j]);
            }
        }
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < m; i++) {
                cols.append(grid[i][j]);
            }
        }
        boolean[] inRow = covered(rows.toString(), pattern);
        boolean[] inCol = covered(cols.toString(), pattern);
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (inRow[i * n + j] && inCol[j * m + i]) { // the same cell in both readings
                    count++;
                }
            }
        }
        return count;
    }

    /** Positions of text covered by at least one match of p (KMP + difference array). */
    private boolean[] covered(String text, String p) {
        int len = p.length();
        int[] fail = new int[len];
        for (int i = 1, k = 0; i < len; i++) {
            while (k > 0 && p.charAt(i) != p.charAt(k)) {
                k = fail[k - 1];
            }
            if (p.charAt(i) == p.charAt(k)) {
                k++;
            }
            fail[i] = k;
        }
        int[] diff = new int[text.length() + 1];
        for (int i = 0, k = 0; i < text.length(); i++) {
            while (k > 0 && text.charAt(i) != p.charAt(k)) {
                k = fail[k - 1];
            }
            if (text.charAt(i) == p.charAt(k)) {
                k++;
            }
            if (k == len) {
                diff[i - len + 1]++; // a match covers i - len + 1 .. i
                diff[i + 1]--;
                k = fail[k - 1];
            }
        }
        boolean[] res = new boolean[text.length()];
        int run = 0;
        for (int i = 0; i < text.length(); i++) {
            run += diff[i];
            res[i] = run > 0;
        }
        return res;
    }
}
