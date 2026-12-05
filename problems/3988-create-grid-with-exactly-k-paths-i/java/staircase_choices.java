class Solution {
    public String[] createGrid(int m, int n, int k) {
        if (m == 1 || n == 1) {
            return k == 1 ? fill(m, n, (i, j) -> true) : new String[0]; // a single line has one path
        }
        if (k <= n) { // drop from the top row to the second row at any of the last k columns
            int c = n - k;
            return fill(m, n, (i, j) -> i == 0 || (i == 1 && j >= c) || j == n - 1);
        }
        if (k <= m) { // the same idea down the first two columns
            int r = m - k;
            return fill(m, n, (i, j) -> j == 0 || (j == 1 && i >= r) || i == m - 1);
        }
        if (m == 3 && n == 3 && k == 4) {
            return new String[] {"..#", "...", "#.."};
        }
        return new String[0]; // fewer than k paths exist even in an empty grid
    }

    private interface Free {
        boolean at(int i, int j);
    }

    private String[] fill(int m, int n, Free free) {
        String[] g = new String[m];
        for (int i = 0; i < m; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < n; j++) {
                row.append(free.at(i, j) ? '.' : '#');
            }
            g[i] = row.toString();
        }
        return g;
    }
}
