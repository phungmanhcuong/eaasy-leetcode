class Solution:
    def lastSubstring(self, s: str) -> str:
        largest = max(s)
        # the answer starts with the largest letter; compare only those suffixes
        return max(s[i:] for i, c in enumerate(s) if c == largest)
