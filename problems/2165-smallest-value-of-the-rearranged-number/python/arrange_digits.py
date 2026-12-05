class Solution:
    def smallestNumber(self, num: int) -> int:
        if num == 0:
            return 0
        d = sorted(str(abs(num)))
        if num < 0:
            return -int("".join(reversed(d)))  # the biggest absolute value is the smallest negative number
        first = next(i for i, c in enumerate(d) if c != "0")
        d[0], d[first] = d[first], d[0]  # no leading zero: the smallest non-zero digit goes first
        return int("".join(d))
