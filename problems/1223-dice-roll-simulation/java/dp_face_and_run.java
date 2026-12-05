class Solution {
    public int dieSimulator(int n, int[] rollMax) {
        final long mod = 1_000_000_007;
        long[][] cur = new long[6][16]; // cur[f][r]: sequences ending with exactly r consecutive copies of f
        for (int f = 0; f < 6; f++) {
            cur[f][1] = 1;
        }
        for (int i = 2; i <= n; i++) {
            long[][] next = new long[6][16];
            for (int f = 0; f < 6; f++) {
                for (int r = 1; r <= rollMax[f]; r++) {
                    long count = cur[f][r];
                    if (count == 0) {
                        continue;
                    }
                    for (int g = 0; g < 6; g++) {
                        if (g != f) {
                            next[g][1] = (next[g][1] + count) % mod; // a different face starts a new run
                        } else if (r + 1 <= rollMax[f]) {
                            next[f][r + 1] = (next[f][r + 1] + count) % mod; // the run grows, if allowed
                        }
                    }
                }
            }
            cur = next;
        }
        long total = 0;
        for (long[] row : cur) {
            for (long v : row) {
                total += v;
            }
        }
        return (int) (total % mod);
    }
}
