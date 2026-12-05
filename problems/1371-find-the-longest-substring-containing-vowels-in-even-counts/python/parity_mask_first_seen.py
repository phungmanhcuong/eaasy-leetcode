class Solution:
    def findTheLongestSubstring(self, s: str) -> int:
        first = {0: -1}  # parity pattern -> earliest index where it appeared (-1: the empty prefix)
        mask = best = 0
        for i, ch in enumerate(s):
            bit = "aeiou".find(ch)
            if bit >= 0:
                mask ^= 1 << bit  # flip the parity of this vowel
            if mask in first:
                best = max(best, i - first[mask])  # between equal masks every vowel count is even
            else:
                first[mask] = i
        return best
