class Solution {
    public int dieSimulator(int n, int[] rollMax) {
        final long mod = 1_000_000_007;
        long[][] ways = new long[n + 1][6]; // ways[i][f]: valid sequences of length i that end with face f
        long[] total = new long[n + 1]; // all valid sequences of length i
        total[0] = 1; // the empty sequence: ends with no face
        for (int i = 1; i <= n; i++) {
            for (int f = 0; f < 6; f++) {
                // the sequence ends with a run of exactly k copies of f, preceded by something not ending in f
                for (int k = 1; k <= rollMax[f] && k <= i; k++) {
                    ways[i][f] += total[i - k] - ways[i - k][f] + mod;
                }
                ways[i][f] %= mod;
                total[i] += ways[i][f];
            }
            total[i] %= mod;
        }
        return (int) total[n];
    }
}
