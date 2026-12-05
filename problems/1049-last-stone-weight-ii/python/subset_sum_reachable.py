class Solution:
    def lastStoneWeightII(self, stones: List[int]) -> int:
        total = sum(stones)
        reachable = 1  # bit x is set iff some subset of the stones sums to x
        for s in stones:
            reachable |= reachable << s
        half = total // 2
        # the largest reachable sum not above half: groups of weight x and total - x
        x = next(x for x in range(half, -1, -1) if reachable >> x & 1)
        return total - 2 * x
