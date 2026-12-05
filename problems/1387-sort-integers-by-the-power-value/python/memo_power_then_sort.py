class Solution:
    def getKth(self, lo: int, hi: int, k: int) -> int:
        @cache
        def power(x: int) -> int:
            """Steps to reach 1: halve even numbers, map odd x to 3x + 1."""
            if x == 1:
                return 0
            return 1 + power(x // 2 if x % 2 == 0 else 3 * x + 1)

        return sorted(range(lo, hi + 1), key=lambda x: (power(x), x))[k - 1]  # fewer steps first, then smaller
