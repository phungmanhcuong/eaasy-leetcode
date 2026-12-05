class Solution:
    def numWays(self, steps: int, arrLen: int) -> int:
        mod = 1_000_000_007
        width = min(arrLen, steps // 2 + 1)  # farther positions cannot get back to 0 in time
        ways = [1] + [0] * (width - 1)  # ways[p]: walks of the current length that end at position p
        for _ in range(steps):
            ways = [
                (ways[p] + (ways[p - 1] if p > 0 else 0) + (ways[p + 1] if p + 1 < width else 0)) % mod
                for p in range(width)  # stay, came from the left, came from the right
            ]
        return ways[0]
