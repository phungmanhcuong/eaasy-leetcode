class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
        best = -inf
        prefix = 0  # sum of nums[:i + 1]
        min_prefix = 0  # the smallest prefix sum before i (the empty prefix counts: 0)
        for x in nums:
            prefix += x
            best = max(best, prefix - min_prefix)  # best subarray ending here
            min_prefix = min(min_prefix, prefix)
        return best
