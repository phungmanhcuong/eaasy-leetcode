class Solution:
    def kInversePairs(self, n: int, k: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * k  # ways[j]: permutations of the current size with exactly j inversions (size 1)
        for size in range(2, n + 1):
            nxt = [0] * (k + 1)
            window = 0  # sum of ways[j - (size - 1) .. j]
            for j in range(k + 1):
                window += ways[j]
                if j >= size:
                    window -= ways[j - size]  # more than size - 1 new inversions is impossible
                nxt[j] = window % mod
            ways = nxt
        return ways[k]
