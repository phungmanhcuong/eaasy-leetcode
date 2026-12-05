class Solution {
    public int checkRecord(int n) {
        final int mod = 1_000_000_007;
        // noA[k]: records of length k over {P, L} without three consecutive L
        long[] noA = new long[Math.max(n + 1, 4)];
        noA[0] = 1;
        noA[1] = 2;
        noA[2] = 4;
        for (int k = 3; k <= n; k++) {
            // the record ends with P, PL or PLL, preceded by any valid shorter record
            noA[k] = (noA[k - 1] + noA[k - 2] + noA[k - 3]) % mod;
        }
        long total = noA[n]; // no absence at all
        for (int i = 0; i < n; i++) { // the single absence is on day i
            total = (total + noA[i] * noA[n - 1 - i]) % mod;
        }
        return (int) total;
    }
}
