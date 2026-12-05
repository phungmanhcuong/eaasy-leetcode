class Solution:
    def beautifulNumbers(self, l: int, r: int) -> int:
        def count(x: int) -> int:
            if x <= 0:
                return 0
            digits = list(map(int, str(x)))

            @lru_cache(None)
            def go(pos: int, total: int, prod: int, tight: bool, started: bool) -> int:
                """Beautiful numbers from position pos on, given the digits chosen so far."""
                if pos == len(digits):
                    return 1 if started and prod % total == 0 else 0  # product divisible by sum
                limit = digits[pos] if tight else 9
                res = 0
                for d in range(limit + 1):
                    now = started or d > 0
                    res += go(pos + 1, total + d, prod * d if now else 1, tight and d == limit, now)
                return res

            return go(0, 0, 1, True, False)

        return count(r) - count(l - 1)
