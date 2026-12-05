class Solution:
    def getDescentPeriods(self, prices: List[int]) -> int:
        total = run = 0
        for i, p in enumerate(prices):
            run = run + 1 if i and p == prices[i - 1] - 1 else 1
            total += run  # smooth periods that end on day i
        return total
