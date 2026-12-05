class Solution:
    def maxProfit(self, prices: List[int], strategy: List[int], k: int) -> int:
        n = len(prices)
        gain = [0, *accumulate(s * p for s, p in zip(strategy, prices))]  # prefix sums of strategy * price
        price = [0, *accumulate(prices)]
        base = gain[n]
        best = base  # changing nothing is allowed
        for l in range(n - k + 1):
            r = l + k  # window l .. r-1
            best = max(best, base - (gain[r] - gain[l]) + (price[r] - price[l + k // 2]))  # second half now sells
        return best
