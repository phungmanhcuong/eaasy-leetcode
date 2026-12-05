class Solution:
    def maxValueOfCoins(self, piles: List[List[int]], k: int) -> int:
        dp = [0] + [-inf] * k  # dp[j]: best value with exactly j coins from the piles seen so far
        for pile in piles:
            top = list(accumulate(pile[:k], initial=0))  # top[t]: value of the top t coins
            dp = [max(dp[j - t] + top[t] for t in range(min(j, len(pile)) + 1)) for j in range(k + 1)]
        return dp[k]
