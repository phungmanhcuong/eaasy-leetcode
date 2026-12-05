class Solution {
    public int numberOfWays(int n, int x, int y) {
        final long mod = 1_000_000_007;
        int m = Math.min(n, x);
        long[][] onto = new long[n + 1][m + 1]; // onto[i][k]: ways to put i performers on k labelled stages, none empty
        onto[0][0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= Math.min(i, m); k++) {
                // the new performer joins one of the k used stages, or opens one of k new stages
                onto[i][k] = (onto[i - 1][k] * k + onto[i - 1][k - 1] * k) % mod;
            }
        }
        long total = 0;
        long choose = 1; // C(x, k)
        long scores = 1; // y^k
        for (int k = 1; k <= m; k++) {
            choose = choose * (x - k + 1) % mod * inverse(k, mod) % mod;
            scores = scores * y % mod;
            total = (total + choose * onto[n][k] % mod * scores) % mod;
        }
        return (int) total;
    }

    private long inverse(long a, long mod) {
        long r = 1;
        long e = mod - 2;
        a %= mod;
        while (e > 0) {
            if ((e & 1) == 1) {
                r = r * a % mod;
            }
            a = a * a % mod;
            e >>= 1;
        }
        return r;
    }
}
