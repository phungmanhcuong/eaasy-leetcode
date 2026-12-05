class Solution:
    def canWinNim(self, n: int) -> bool:
        return n % 4 != 0  # from a multiple of 4 every move leaves a non-multiple; the opponent restores it
