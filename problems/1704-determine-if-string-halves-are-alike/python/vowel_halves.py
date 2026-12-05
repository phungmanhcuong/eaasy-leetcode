class Solution:
    def halvesAreAlike(self, s: str) -> bool:
        half = len(s) // 2
        count = lambda part: sum(c in "aeiouAEIOU" for c in part)
        return count(s[:half]) == count(s[half:])
