class Solution:
    def integerReplacement(self, n: int) -> int:
        @cache
        def steps(x: int) -> int:
            if x == 1:
                return 0
            if x % 2 == 0:
                return 1 + steps(x // 2)
            # x - 1 and x + 1 are both even: fold the following halving into the step count
            return 2 + min(steps((x - 1) // 2), steps((x + 1) // 2))

        return steps(n)
