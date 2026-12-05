class Solution:
    def minimumCost(self, s: str) -> int:
        n = len(s)
        # each boundary is fixed by flipping the part before it (cost i) or after it (cost n - i)
        return sum(min(i, n - i) for i in range(1, n) if s[i] != s[i - 1])
