class Solution:
    def numberOfWays(self, n: int, x: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * n  # ways[s]: sets of distinct powers adding up to s
        base = 1
        while base ** x <= n:
            p = base ** x
            for s in range(n, p - 1, -1):  # high to low: each power used at most once
                ways[s] = (ways[s] + ways[s - p]) % mod
            base += 1
        return ways[n]
