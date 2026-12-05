class Solution:
    def sumOfPower(self, nums: List[int], k: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * k  # ways[s]: (outer, inner) choices so far whose inner sum is s
        for x in nums:
            for s in range(k, -1, -1):
                take = ways[s - x] if s >= x else 0  # x in both
                ways[s] = (2 * ways[s] + take) % mod  # x left out, or in the outer only
        return ways[k]
