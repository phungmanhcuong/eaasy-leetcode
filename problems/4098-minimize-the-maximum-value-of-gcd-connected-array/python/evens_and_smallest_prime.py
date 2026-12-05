class Solution:
    def minimumMaxValue(self, n: int, index: int, value: int) -> int:
        if value == 1:
            return -1  # 1 shares no factor with anything
        p = next((d for d in range(2, isqrt(value) + 1) if value % d == 0), value)  # smallest prime factor
        longest = value // 2 if value % 2 == 0 else (value - p) // 2 + 1  # 2, 4, ..., then value
        if index + 1 > longest:
            return -1  # not enough room below value
        after = n - 1 - index  # numbers still to place after value
        if after == 0:
            return value
        first = value + 2 if value % 2 == 0 else value + p  # the smallest next number sharing a factor with value
        return first + 2 * (after - 1)  # then even numbers, 2 apart
