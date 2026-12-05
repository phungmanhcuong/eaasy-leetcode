class Solution:
    def maxSumOfSquares(self, num: int, sum: int) -> str:
        if sum > 9 * num:
            return ""  # too much for num digits
        digits = []
        for _ in range(num):
            d = min(9, sum)  # as many 9s as possible, biggest first
            digits.append(str(d))
            sum -= d
        return "".join(digits)
