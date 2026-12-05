class Solution:
    def countKeyChanges(self, s: str) -> int:
        t = s.lower()  # Shift does not count as a different key
        return sum(1 for a, b in zip(t, t[1:]) if a != b)
