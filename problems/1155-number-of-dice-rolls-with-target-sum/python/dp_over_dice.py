class Solution:
    def numRollsToTarget(self, n: int, k: int, target: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * target  # ways[s]: rolls of the dice used so far that sum to s
        for _ in range(n):
            # the new die shows a face between 1 and k
            ways = [sum(ways[max(0, s - k) : s]) % mod for s in range(target + 1)]
        return ways[target]
