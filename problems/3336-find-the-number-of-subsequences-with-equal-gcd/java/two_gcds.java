class Solution {
    public int subsequencePairCount(int[] nums) {
        final long mod = 1_000_000_007;
        int m = 0;
        for (int x : nums) {
            m = Math.max(m, x);
        }
        long[][] ways = new long[m + 1][m + 1]; // ways[g1][g2]: gcds so far (0 = still empty)
        ways[0][0] = 1;
        for (int x : nums) {
            long[][] next = new long[m + 1][m + 1];
            for (int a = 0; a <= m; a++) {
                for (int b = 0; b <= m; b++) {
                    long w = ways[a][b];
                    if (w == 0) {
                        continue;
                    }
                    next[a][b] = (next[a][b] + w) % mod; // x goes nowhere
                    int ga = gcd(a, x);
                    next[ga][b] = (next[ga][b] + w) % mod; // x joins the first sequence
                    int gb = gcd(b, x);
                    next[a][gb] = (next[a][gb] + w) % mod; // x joins the second sequence
                }
            }
            ways = next;
        }
        long total = 0;
        for (int g = 1; g <= m; g++) {
            total = (total + ways[g][g]) % mod; // both non-empty with the same gcd
        }
        return (int) total;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
