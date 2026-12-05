class Solution:
    def beautifulPartitions(self, s: str, k: int, minLength: int) -> int:
        mod = 1_000_000_007
        n = len(s)
        prime = set("2357")
        if s[0] not in prime or s[-1] in prime:
            return 0  # every part must start prime and end non-prime
        cut = [False] + [s[i - 1] not in prime and (i == n or s[i] in prime) for i in range(1, n + 1)]
        prev = [1] + [0] * n  # ways with j - 1 parts ending exactly at each cut
        for _ in range(k):
            cur = [0] * (n + 1)
            running = 0  # ways[j - 1][p] over cut points p <= i - minLength
            for i in range(1, n + 1):
                p = i - minLength
                if p >= 0 and (p == 0 or cut[p]):
                    running = (running + prev[p]) % mod
                if cut[i]:
                    cur[i] = running
            prev = cur
        return prev[n]
