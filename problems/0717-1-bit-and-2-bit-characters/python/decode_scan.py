class Solution:
    def isOneBitCharacter(self, bits: List[int]) -> bool:
        i = 0
        while i < len(bits) - 1:
            i += 2 if bits[i] == 1 else 1  # a leading 1 always takes the next bit with it
        return i == len(bits) - 1  # the scan stopped exactly on the last 0: it is a character of its own
