class Solution:
    def numTilings(self, n: int) -> int:
        mod = 1_000_000_007
        full_prev, full = 1, 1  # ways to cover exactly the first i - 2 and i - 1 columns
        partial = 0  # first i - 1 columns covered plus ONE cell of the next column (for a fixed row)
        for _ in range(2, n + 1):
            # full: a vertical domino, two horizontal dominoes, or a tromino closing either partial shape
            # partial: a tromino on a full board, or a horizontal domino extending a partial one
            full_prev, full, partial = full, (full + full_prev + 2 * partial) % mod, (full_prev + partial) % mod
        return full
