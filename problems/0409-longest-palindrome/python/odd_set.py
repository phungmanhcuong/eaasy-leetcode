class Solution:
    def longestPalindrome(self, s: str) -> int:
        unpaired = set()
        length = 0
        for c in s:
            if c in unpaired:  # the letter was waiting for a partner
                unpaired.remove(c)
                length += 2
            else:
                unpaired.add(c)
        return length + 1 if unpaired else length
