class Solution {
    public int numTilings(int n) {
        final int mod = 1_000_000_007;
        long fullPrev = 1; // full[i - 2]: ways to cover the first i - 2 columns exactly
        long full = 1; // full[i - 1]
        long partial = 0; // partial[i - 1]: first i - 1 columns covered plus ONE cell of the next column (fixed row)
        for (int i = 2; i <= n; i++) {
            // full[i]: add a vertical domino, two horizontal dominoes, or a tromino closing either partial shape
            long nextFull = (full + fullPrev + 2 * partial) % mod;
            // partial[i]: a tromino on a full board, or a horizontal domino extending a partial one
            long nextPartial = (fullPrev + partial) % mod;
            fullPrev = full;
            full = nextFull;
            partial = nextPartial;
        }
        return (int) full;
    }
}
