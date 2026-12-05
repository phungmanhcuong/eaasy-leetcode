class Solution:
    def hasSpecialSubstring(self, s: str, k: int) -> bool:
        return any(len(list(g)) == k for _, g in groupby(s))  # a whole run of exactly k letters
