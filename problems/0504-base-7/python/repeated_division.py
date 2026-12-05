class Solution:
    def convertToBase7(self, num: int) -> str:
        if num == 0:
            return "0"
        n = abs(num)
        digits = []
        while n:
            n, d = divmod(n, 7)
            digits.append(str(d))  # the lowest remaining digit
        if num < 0:
            digits.append("-")
        return "".join(reversed(digits))
