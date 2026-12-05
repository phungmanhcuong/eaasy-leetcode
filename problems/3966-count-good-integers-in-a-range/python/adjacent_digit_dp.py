class Solution:
    def goodIntegers(self, l: int, r: int, k: int) -> int:
        def up_to(x: int) -> int:
            """Good numbers from 1 to x."""
            if x <= 0:
                return 0
            digits = list(map(int, str(x)))

            @lru_cache(None)
            def go(pos: int, prev: int, tight: bool) -> int:
                """prev: the previous digit, or 10 if the number has not started."""
                if pos == len(digits):
                    return 1
                total = 0
                for d in range(digits[pos] + 1 if tight else 10):
                    now_tight = tight and d == digits[pos]
                    if prev == 10:
                        total += go(pos + 1, 10 if d == 0 else d, now_tight)  # still a leading zero, or the first digit
                    elif abs(d - prev) <= k:
                        total += go(pos + 1, d, now_tight)
                return total

            return go(0, 10, True) - 1  # drop the number 0 (all leading zeros)

        return up_to(r) - up_to(l - 1)
