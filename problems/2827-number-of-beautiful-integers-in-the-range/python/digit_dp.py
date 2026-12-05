class Solution:
    def numberOfBeautifulIntegers(self, low: int, high: int, k: int) -> int:
        def up_to(x: int) -> int:
            """Beautiful numbers from 1 to x."""
            if x <= 0:
                return 0
            digits = str(x)

            @cache
            def go(pos: int, balance: int, rem: int, tight: bool, started: bool) -> int:
                if pos == len(digits):
                    return 1 if started and balance == 0 and rem == 0 else 0
                limit = int(digits[pos]) if tight else 9
                total = 0
                for d in range(limit + 1):
                    now_tight = tight and d == limit
                    if not started and d == 0:
                        total += go(pos + 1, 0, 0, now_tight, False)  # still a leading zero
                    else:
                        b = balance + (1 if d % 2 == 0 else -1)  # +1 for an even digit, -1 for an odd one
                        total += go(pos + 1, b, (rem * 10 + d) % k, now_tight, True)
                return total

            return go(0, 0, 0, True, False)

        return up_to(high) - up_to(low - 1)
