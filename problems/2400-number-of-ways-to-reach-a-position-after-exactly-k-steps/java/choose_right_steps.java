class Solution {
    public int numberOfWays(int startPos, int endPos, int k) {
        final long mod = 1_000_000_007;
        int d = Math.abs(endPos - startPos);
        if (d > k || (k + d) % 2 == 1) {
            return 0; // too far, or the wrong parity
        }
        int right = (k + d) / 2; // steps towards the end point
        long[] row = new long[k + 1]; // one row of Pascal's triangle: row[j] = C(i, j)
        row[0] = 1;
        for (int i = 1; i <= k; i++) {
            for (int j = i; j > 0; j--) {
                row[j] = (row[j] + row[j - 1]) % mod;
            }
        }
        return (int) row[right]; // which of the k steps go the right way
    }
}
