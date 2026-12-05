class Solution:
    def isSameAfterReversals(self, num: int) -> bool:
        return num == 0 or num % 10 != 0  # reversing drops trailing zeros, and only those are lost
