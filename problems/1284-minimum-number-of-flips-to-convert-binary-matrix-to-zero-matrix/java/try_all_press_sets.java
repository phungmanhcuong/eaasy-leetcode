class Solution {
    public int minFlips(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int cells = m * n;
        int start = 0;
        int[] effect = new int[cells]; // bits flipped by pressing each cell
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int i = r * n + c;
                if (mat[r][c] == 1) {
                    start |= 1 << i;
                }
                int[][] around = {{0, 0}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}};
                for (int[] d : around) {
                    int nr = r + d[0];
                    int nc = c + d[1];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                        effect[i] |= 1 << (nr * n + nc);
                    }
                }
            }
        }
        int best = -1;
        for (int presses = 0; presses < (1 << cells); presses++) { // each cell pressed once or not at all
            int state = start;
            for (int i = 0; i < cells; i++) {
                if ((presses >> i & 1) == 1) {
                    state ^= effect[i];
                }
            }
            if (state == 0) {
                int count = Integer.bitCount(presses);
                if (best < 0 || count < best) {
                    best = count;
                }
            }
        }
        return best;
    }
}
