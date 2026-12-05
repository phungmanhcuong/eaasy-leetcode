class Solution:
    def totalWaviness(self, num1: int, num2: int) -> int:
        def total(x: int) -> int:
            """Total waviness of all numbers from 1 to x."""
            if x < 100:
                return 0  # fewer than 3 digits
            digits = list(map(int, str(x)))

            @lru_cache(None)
            def go(pos: int, p1: int, p2: int, tight: bool):
                """(numbers, total waviness) for the remaining places; p1, p2 = last two digits (10 = none)."""
                if pos == len(digits):
                    return 1, 0
                count = wave = 0
                for d in range(digits[pos] + 1 if tight else 10):
                    started = p2 != 10 or d != 0  # leading zeros do not count as digits
                    c, w = go(pos + 1, p2 if started else 10, d if started else 10, tight and d == digits[pos])
                    here = 1 if p1 != 10 and p2 != 10 and ((p2 > p1 and p2 > d) or (p2 < p1 and p2 < d)) else 0
                    count += c
                    wave += w + here * c  # a peak here counts once for every number below
                return count, wave

            return go(0, 10, 10, True)[1]

        return total(num2) - total(num1 - 1)
