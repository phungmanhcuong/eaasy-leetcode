class Solution:
    def checkIfCanBreak(self, s1: str, s2: str) -> bool:
        pairs = list(zip(sorted(s1), sorted(s2)))
        return all(a >= b for a, b in pairs) or all(b >= a for a, b in pairs)
