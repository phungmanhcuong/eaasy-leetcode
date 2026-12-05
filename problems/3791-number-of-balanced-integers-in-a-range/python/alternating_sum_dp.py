class Solution:
    def countBalanced(self, low: int, high: int) -> int:
        def count(x: int) -> int:
            """Balanced numbers from 1 to x."""
            if x < 10:
                return 0  # one digit is never enough
            digits = list(map(int, str(x)))

            @lru_cache(None)
            def go(pos: int, diff: int, parity: int, tight: bool, started: bool) -> int:
                """diff: odd-position sum minus even-position sum; parity 0: next digit is at an odd position."""
                if pos == len(digits):
                    return 1 if started and diff == 0 else 0
                total = 0
                for d in range(digits[pos] + 1 if tight else 10):
                    now_tight = tight and d == digits[pos]
                    if not started and d == 0:
                        total += go(pos + 1, 0, 0, now_tight, False)  # still a leading zero
                    else:
                        total += go(pos + 1, diff + d if parity == 0 else diff - d, 1 - parity, now_tight, True)
                return total

            return go(0, 0, 0, True, False)

        return count(high) - count(low - 1)
