class Solution:
    def countSegments(self, s: str) -> int:
        return len(s.split())  # split() without arguments drops empty pieces and surrounding whitespace
