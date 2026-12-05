class Solution {
    public int numMusicPlaylists(int n, int goal, int k) {
        final long mod = 1_000_000_007;
        long[] ways = new long[n + 1]; // ways[j]: playlists of the current length that use exactly j different songs
        ways[0] = 1;
        for (int len = 1; len <= goal; len++) {
            long[] next = new long[n + 1];
            for (int j = 1; j <= Math.min(len, n); j++) {
                // the last song is new: any of the n - (j - 1) songs not used before
                next[j] = ways[j - 1] * (n - j + 1) % mod;
                // the last song is a replay: one of the j used songs, except the k most recent ones
                if (j > k) {
                    next[j] = (next[j] + ways[j] * (j - k)) % mod;
                }
            }
            ways = next;
        }
        return (int) ways[n];
    }
}
