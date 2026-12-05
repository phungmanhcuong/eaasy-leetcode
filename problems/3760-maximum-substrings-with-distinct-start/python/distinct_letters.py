class Solution:
    def maxDistinct(self, s: str) -> int:
        return len(set(s))  # one piece per different letter
