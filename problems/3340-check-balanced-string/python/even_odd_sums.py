class Solution:
    def isBalanced(self, num: str) -> bool:
        digits = list(map(int, num))
        return sum(digits[0::2]) == sum(digits[1::2])  # even positions vs odd positions
