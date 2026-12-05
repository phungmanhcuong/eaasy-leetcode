class Solution:
    def divisorGame(self, n: int) -> bool:
        return n % 2 == 0  # the player facing an even number can always hand over an odd one
