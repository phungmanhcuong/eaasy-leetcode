class Solution:
    def countRotations(self, s: str, k: int) -> int:
        n = len(s)
        count = 0
        for r in range(n):  # the rotation starts at index r
            t = s[r:] + s[:r]
            count += sum(1 for a, b in zip(t, t[1:]) if a == b) == k
        return count
