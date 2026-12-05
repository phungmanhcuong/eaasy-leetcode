class Solution:
    def maxRepeating(self, sequence: str, word: str) -> int:
        k = 0
        while word * (k + 1) in sequence:  # word repeated k + 1 times still appears
            k += 1
        return k
