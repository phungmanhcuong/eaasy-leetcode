class Solution:
    def rearrangeSticks(self, n: int, k: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * k  # ways[j]: arrangements of the sticks so far with j visible
        for m in range(1, n + 1):  # add sticks so that the new one is the shortest
            for j in range(min(m, k), 0, -1):
                # the new shortest stick in front: visible; behind any of the m - 1 others: hidden
                ways[j] = (ways[j - 1] + (m - 1) * ways[j]) % mod
            ways[0] = 0  # with at least one stick, something is always visible
        return ways[k]
