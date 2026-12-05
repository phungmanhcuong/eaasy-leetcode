class Solution:
    def isOneBitCharacter(self, bits: List[int]) -> bool:
        ones = 0
        i = len(bits) - 2
        while i >= 0 and bits[i] == 1:  # the block of ones directly before the last bit
            ones += 1
            i -= 1
        return ones % 2 == 0  # they pair up among themselves; an odd one would take the final 0
