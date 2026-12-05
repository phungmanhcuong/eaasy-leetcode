class Solution:
    def countDigitOne(self, n: int) -> int:
        return sum(str(x).count("1") for x in range(1, n + 1))
