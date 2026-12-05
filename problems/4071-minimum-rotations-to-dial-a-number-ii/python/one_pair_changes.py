class Solution:
    def minRotations(self, n: int, s: str) -> int:
        d = [int(c) for c in s]

        def dist(a: int, b: int) -> int:
            x = abs(a - b)
            return min(x, 10 - x)

        base = dist(0, d[0]) + sum(dist(a, b) for a, b in zip(d, d[1:]))  # dialing without any reversal
        best = base
        for k in range(n):  # reverse s[k:]: only the move into it changes
            before = d[k - 1] if k else 0
            best = min(best, base - dist(before, d[k]) + dist(before, d[-1]))
        return best
