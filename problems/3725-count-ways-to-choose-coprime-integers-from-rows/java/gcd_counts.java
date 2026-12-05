class Solution {
    public int countCoprime(int[][] mat) {
        final long mod = 1_000_000_007L;
        int maxV = 0;
        for (int[] row : mat) {
            for (int x : row) {
                maxV = Math.max(maxV, x);
            }
        }
        int[][] g = new int[maxV + 1][maxV + 1]; // gcd table
        for (int a = 0; a <= maxV; a++) {
            for (int b = 0; b <= maxV; b++) {
                g[a][b] = gcd(a, b);
            }
        }
        long[] ways = new long[maxV + 1]; // ways[d]: choices so far with gcd d (0 = nothing chosen)
        ways[0] = 1;
        for (int[] row : mat) {
            long[] next = new long[maxV + 1];
            for (int d = 0; d <= maxV; d++) {
                if (ways[d] == 0) {
                    continue;
                }
                for (int x : row) {
                    int nd = g[d][x]; // pick x from this row
                    next[nd] = (next[nd] + ways[d]) % mod;
                }
            }
            ways = next;
        }
        return (int) ways[1];
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
