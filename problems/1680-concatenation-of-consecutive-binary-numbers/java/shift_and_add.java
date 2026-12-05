class Solution {
    public int concatenatedBinary(int n) {
        final long mod = 1_000_000_007;
        long result = 0;
        int bits = 0; // the bit length of i
        for (int i = 1; i <= n; i++) {
            if ((i & (i - 1)) == 0) {
                bits++; // i is a power of two: one more bit from here on
            }
            result = ((result << bits) | i) % mod; // make room for i's bits, then write them
        }
        return (int) result;
    }
}
