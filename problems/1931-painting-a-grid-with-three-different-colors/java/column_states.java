class Solution {
    public int colorTheGrid(int m, int n) {
        final long mod = 1_000_000_007;
        List<int[]> cols = new ArrayList<>(); // valid colourings of one column of height m
        build(m, new int[m], 0, cols);
        int s = cols.size();
        boolean[][] fits = new boolean[s][s];
        for (int a = 0; a < s; a++) {
            for (int b = 0; b < s; b++) {
                boolean ok = true;
                for (int r = 0; r < m && ok; r++) {
                    ok = cols.get(a)[r] != cols.get(b)[r]; // side by side: no equal colours in a row
                }
                fits[a][b] = ok;
            }
        }
        long[] ways = new long[s];
        Arrays.fill(ways, 1); // the first column
        for (int c = 1; c < n; c++) {
            long[] next = new long[s];
            for (int a = 0; a < s; a++) {
                for (int b = 0; b < s; b++) {
                    if (fits[a][b]) {
                        next[b] = (next[b] + ways[a]) % mod;
                    }
                }
            }
            ways = next;
        }
        long total = 0;
        for (long w : ways) {
            total = (total + w) % mod;
        }
        return (int) total;
    }

    private void build(int m, int[] col, int r, List<int[]> out) {
        if (r == m) {
            out.add(col.clone());
            return;
        }
        for (int color = 0; color < 3; color++) {
            if (r == 0 || col[r - 1] != color) { // no equal colours above each other
                col[r] = color;
                build(m, col, r + 1, out);
            }
        }
    }
}
