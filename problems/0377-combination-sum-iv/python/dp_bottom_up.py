class Solution:
    def combinationSum4(self, nums: List[int], target: int) -> int:
        ways = [1] + [0] * target  # ways[t]: number of ordered sequences that sum to t; the empty one for 0
        for t in range(1, target + 1):
            ways[t] = sum(ways[t - x] for x in nums if x <= t)  # by the LAST number of the sequence
        return ways[target]
