class Solution:
    def countDistinct(self, n: int) -> int:
        s = str(n)
        length = len(s)
        count = sum(9 ** l for l in range(1, length))  # every zero-free number with fewer digits
        for i, ch in enumerate(s):  # same length: go digit by digit
            d = int(ch)
            if d == 0:
                return count  # n itself and everything after this prefix has a zero
            count += (d - 1) * 9 ** (length - 1 - i)  # a smaller non-zero digit here
        return count + 1  # n itself is zero-free
