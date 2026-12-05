class Solution {
    private static final long MOD = 1_000_000_007;
    private long[][] memo;
    private int n;
    private int k;

    public int numMusicPlaylists(int n, int goal, int k) {
        this.n = n;
        this.k = k;
        memo = new long[goal + 1][n + 1];
        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }
        return (int) count(goal, n);
    }

    /** Playlists of the given length that use exactly `distinct` different songs. */
    private long count(int length, int distinct) {
        if (length == 0) {
            return distinct == 0 ? 1 : 0;
        }
        if (distinct == 0 || distinct > length) {
            return 0;
        }
        if (memo[length][distinct] >= 0) {
            return memo[length][distinct];
        }
        long res = count(length - 1, distinct - 1) * (n - distinct + 1) % MOD; // the last song is new
        if (distinct > k) {
            res = (res + count(length - 1, distinct) * (distinct - k)) % MOD; // the last song is a replay
        }
        memo[length][distinct] = res;
        return res;
    }
}
