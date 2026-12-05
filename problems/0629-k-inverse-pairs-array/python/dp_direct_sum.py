class Solution:
    def kInversePairs(self, n: int, k: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * k
        for size in range(2, n + 1):
            # the largest element is placed so that it creates `added` new inversions (0 .. size - 1)
            ways = [sum(ways[j - added] for added in range(min(size, j + 1))) % mod for j in range(k + 1)]
        return ways[k]
