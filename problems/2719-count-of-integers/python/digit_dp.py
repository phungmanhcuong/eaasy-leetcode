class Solution:
    def count(self, num1: str, num2: str, min_sum: int, max_sum: int) -> int:
        mod = 1_000_000_007

        def up_to(x: str) -> int:
            """Numbers from 0 to x whose digit sum is in [min_sum, max_sum]."""

            @cache
            def go(pos: int, total: int, tight: bool) -> int:
                if total > max_sum:
                    return 0
                if pos == len(x):
                    return 1 if total >= min_sum else 0
                limit = int(x[pos]) if tight else 9  # while tied to the bound, digits cannot exceed it
                return sum(go(pos + 1, total + d, tight and d == limit) for d in range(limit + 1)) % mod

            return go(0, 0, True)

        own = sum(int(c) for c in num1)
        extra = 1 if min_sum <= own <= max_sum else 0  # num1 itself was removed by the subtraction
        return (up_to(num2) - up_to(num1) + extra) % mod
