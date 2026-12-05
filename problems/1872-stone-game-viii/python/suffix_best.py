class Solution:
    def stoneGameVIII(self, stones: List[int]) -> int:
        prefix = list(accumulate(stones))
        best = prefix[-1]  # taking everything
        for i in range(len(stones) - 2, 0, -1):
            best = max(best, prefix[i] - best)  # take up to i, then the opponent plays on
        return best
