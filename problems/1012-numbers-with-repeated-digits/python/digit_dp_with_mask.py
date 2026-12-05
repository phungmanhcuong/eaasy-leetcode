class Solution:
    def numDupDigitsAtMostN(self, n: int) -> int:
        digits = [int(c) for c in str(n)]

        @cache
        def count(pos: int, mask: int, tight: bool, started: bool) -> int:
            """Numbers (including 0) completing the prefix, with all digits distinct."""
            if pos == len(digits):
                return 1
            limit = digits[pos] if tight else 9
            total = 0
            for d in range(limit + 1):
                next_tight = tight and d == limit
                if not started and d == 0:
                    total += count(pos + 1, mask, next_tight, False)  # still only leading zeros
                elif not mask >> d & 1:
                    total += count(pos + 1, mask | 1 << d, next_tight, True)
            return total

        return n - (count(0, 0, True, False) - 1)  # the count includes 0 (nothing placed): remove it
