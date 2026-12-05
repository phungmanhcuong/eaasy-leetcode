class Solution:
    def getMoneyAmount(self, n: int) -> int:
        @cache
        def cost(lo: int, hi: int) -> int:
            """Money that guarantees a win when the number is known to be in lo..hi."""
            if lo >= hi:
                return 0  # zero or one candidate: no wrong guess can happen
            return min(guess + max(cost(lo, guess - 1), cost(guess + 1, hi))
                       for guess in range((lo + hi) // 2, hi + 1))

        return cost(1, n)
