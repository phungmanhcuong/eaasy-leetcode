class Solution:
    def numberOfGoodSubarraySplits(self, nums: List[int]) -> int:
        ones = [i for i, v in enumerate(nums) if v == 1]
        if not ones:
            return 0  # no 1 at all: no good split
        ways = 1
        for a, b in zip(ones, ones[1:]):
            ways = ways * (b - a) % 1_000_000_007  # the cut can go anywhere between the two 1s
        return ways
