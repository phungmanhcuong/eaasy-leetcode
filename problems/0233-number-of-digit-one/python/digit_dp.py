class Solution:
    def countDigitOne(self, n: int) -> int:
        digits = str(n)

        @cache
        def count(pos: int, ones: int, tight: bool) -> int:
            """Total number of 1 digits over all ways to fill the positions from `pos` on.

            tight: the digits chosen so far equal the prefix of n, so the next digit is limited by n's digit.
            """
            if pos == len(digits):
                return ones
            limit = int(digits[pos]) if tight else 9
            return sum(count(pos + 1, ones + (d == 1), tight and d == limit) for d in range(limit + 1))

        return count(0, 0, True)
