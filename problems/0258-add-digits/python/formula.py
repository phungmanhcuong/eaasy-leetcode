class Solution:
    def addDigits(self, num: int) -> int:
        return 1 + (num - 1) % 9 if num else 0  # shift to 0..8, take the remainder, shift back to 1..9
