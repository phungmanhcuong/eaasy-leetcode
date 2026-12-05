class Solution:
    def stoneGameII(self, piles: List[int]) -> int:
        n = len(piles)
        suffix = [0] * (n + 1)  # suffix[i]: stones in piles[i:]
        for i in range(n - 1, -1, -1):
            suffix[i] = suffix[i + 1] + piles[i]

        @cache
        def best(i: int, m: int) -> int:
            """Most stones the player to move can collect from piles[i:] with limit parameter m."""
            if i + 2 * m >= n:
                return suffix[i]  # everything that is left can be taken at once
            # take x piles; the opponent then plays optimally on the rest: leave them as little as possible
            return suffix[i] - min(best(i + x, max(m, x)) for x in range(1, 2 * m + 1))

        return best(0, 1)
