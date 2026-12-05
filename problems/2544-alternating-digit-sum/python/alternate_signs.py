class Solution:
    def alternateDigitSum(self, n: int) -> int:
        return sum(int(d) if i % 2 == 0 else -int(d) for i, d in enumerate(str(n)))  # the first digit is positive
