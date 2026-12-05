class Solution:
    def monotoneIncreasingDigits(self, n: int) -> int:
        length = len(str(n))
        ones = int("1" * length)  # 11...1 with `length` digits
        res = 0
        # position by position: adding `ones` raises the current digit and all later digits by one
        for _ in range(length):
            while res % 10 < 9 and res + ones <= n:
                res += ones
            ones //= 10  # the next position: 1 repeated over the remaining digits
        return res
