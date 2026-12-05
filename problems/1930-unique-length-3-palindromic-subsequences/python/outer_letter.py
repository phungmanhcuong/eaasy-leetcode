class Solution:
    def countPalindromicSubsequence(self, s: str) -> int:
        count = 0
        for x in set(s):
            first, last = s.find(x), s.rfind(x)
            count += len(set(s[first + 1 : last]))  # x, any different middle letter, x
        return count
