class Solution:
    def countSteppingNumbers(self, low: str, high: str) -> int:
        mod = 1_000_000_007

        def up_to(x: str) -> int:
            """Stepping numbers from 1 to x."""

            @cache
            def go(pos: int, last: int, tight: bool, started: bool) -> int:
                if pos == len(x):
                    return 1 if started else 0
                limit = int(x[pos]) if tight else 9  # while equal to the bound, digits cannot go above it
                total = 0
                for d in range(limit + 1):
                    now_tight = tight and d == limit
                    if not started:
                        total += go(pos + 1, d, now_tight, d != 0)  # leading zeros: not started yet
                    elif abs(d - last) == 1:
                        total += go(pos + 1, d, now_tight, True)  # neighbours differ by exactly 1
                return total % mod

            return go(0, 0, True, False)

        own = all(abs(int(a) - int(b)) == 1 for a, b in zip(low, low[1:]))
        return (up_to(high) - up_to(low) + own) % mod  # low itself was subtracted
