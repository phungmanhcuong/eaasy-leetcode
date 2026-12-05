class Solution:
    def distinctIntegers(self, n: int) -> int:
        return 1 if n == 1 else n - 1  # every number from 2 to n appears
