class Solution:
    def countNumbersWithUniqueDigits(self, n: int) -> int:
        if n == 0:
            return 1

        def extend(length: int, used: int) -> int:
            """Counts the numbers that start with the digits chosen so far (the prefix itself included)."""
            count = 1  # the prefix is a number with unique digits
            if length == n:
                return count
            for d in range(10):
                if not used >> d & 1:
                    count += extend(length + 1, used | 1 << d)
            return count

        return 1 + sum(extend(1, 1 << first) for first in range(1, 10))  # 1 for the number 0; no leading zero
