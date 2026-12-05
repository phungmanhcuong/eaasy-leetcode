class Solution:
    def minDays(self, n: int) -> int:
        @cache
        def days(x: int) -> int:
            if x <= 1:
                return x
            # eat one orange at a time until x is divisible, then do the big step
            return 1 + min(x % 2 + days(x // 2), x % 3 + days(x // 3))

        return days(n)
