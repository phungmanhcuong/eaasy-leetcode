class Solution:
    def stoneGame(self, piles: List[int]) -> bool:
        n = len(piles)
        diff = piles[:]  # diff[i]: best (own - opponent) score on piles[i..j]; starts with j = i
        for length in range(2, n + 1):
            for i in range(n - length + 1):
                j = i + length - 1
                # take the left pile (the rest is i+1..j) or the right pile (the rest is i..j-1);
                # afterwards the opponent moves, so their best difference counts against us
                diff[i] = max(piles[i] - diff[i + 1], piles[j] - diff[i])
        return diff[0] > 0
