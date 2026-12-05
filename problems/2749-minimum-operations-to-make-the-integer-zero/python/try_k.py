class Solution:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        for k in range(1, 61):
            left = num1 - k * num2  # must be the sum of k powers of two
            if left >= k and bin(left).count("1") <= k:
                return k
        return -1
