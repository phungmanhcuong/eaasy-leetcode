class Solution {
    public int numberOfStableArrays(int zero, int one, int limit) {
        final long mod = 1_000_000_007;
        long[][] end0 = new long[zero + 1][one + 1]; // i zeros, j ones, last is 0
        long[][] end1 = new long[zero + 1][one + 1]; // ... last is 1
        for (int i = 1; i <= Math.min(zero, limit); i++) {
            end0[i][0] = 1; // only zeros
        }
        for (int j = 1; j <= Math.min(one, limit); j++) {
            end1[0][j] = 1; // only ones
        }
        for (int i = 1; i <= zero; i++) {
            for (int j = 1; j <= one; j++) {
                // add a 0 to anything; drop the arrays where that makes limit + 1 zeros in a row
                end0[i][j] = end0[i - 1][j] + end1[i - 1][j] - (i > limit ? end1[i - limit - 1][j] : 0);
                end1[i][j] = end1[i][j - 1] + end0[i][j - 1] - (j > limit ? end0[i][j - limit - 1] : 0);
                end0[i][j] = ((end0[i][j] % mod) + mod) % mod;
                end1[i][j] = ((end1[i][j] % mod) + mod) % mod;
            }
        }
        return (int) ((end0[zero][one] + end1[zero][one]) % mod);
    }
}
