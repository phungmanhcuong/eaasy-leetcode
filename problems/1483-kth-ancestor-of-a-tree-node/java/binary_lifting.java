class TreeAncestor {
    private static final int LOG = 17; // 2^16 > 5 * 10^4
    private final int[][] up; // up[j][v]: the ancestor 2^j steps above v (-1 if none)

    public TreeAncestor(int n, int[] parent) {
        up = new int[LOG][n];
        up[0] = parent.clone();
        for (int j = 1; j < LOG; j++) {
            for (int v = 0; v < n; v++) {
                int half = up[j - 1][v];
                up[j][v] = half == -1 ? -1 : up[j - 1][half]; // two jumps of 2^(j-1)
            }
        }
    }

    public int getKthAncestor(int node, int k) {
        for (int j = 0; j < LOG && node != -1; j++) {
            if ((k >> j & 1) == 1) {
                node = up[j][node]; // k is a sum of powers of two: one jump for each set bit
            }
        }
        if (k >= 1 << LOG) {
            return -1;
        }
        return node;
    }
}
