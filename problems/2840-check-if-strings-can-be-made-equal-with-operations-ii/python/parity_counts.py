class Solution:
    def checkStrings(self, s1: str, s2: str) -> bool:
        # letters can only move between positions of the same parity, and freely within them
        return Counter(s1[0::2]) == Counter(s2[0::2]) and Counter(s1[1::2]) == Counter(s2[1::2])
