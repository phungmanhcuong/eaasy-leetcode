class Solution:
    def isIsomorphic(self, s: str, t: str) -> bool:
        to_t = {}
        to_s = {}
        for a, b in zip(s, t):
            # setdefault records a new pair and returns the existing partner otherwise
            if to_t.setdefault(a, b) != b or to_s.setdefault(b, a) != a:
                return False  # a was mapped elsewhere, or b is already taken by another character
        return True
