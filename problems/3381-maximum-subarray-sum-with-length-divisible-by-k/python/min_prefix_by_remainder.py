class Solution:
    def maxSubarraySum(self, nums: List[int], k: int) -> int:
        smallest = [inf] * k  # smallest prefix sum seen at each position mod k
        smallest[0] = 0  # the empty prefix, position 0
        prefix, best = 0, -inf
        for j, x in enumerate(nums, start=1):  # this prefix ends at position j
            prefix += x
            best = max(best, prefix - smallest[j % k])  # the length is a multiple of k
            smallest[j % k] = min(smallest[j % k], prefix)
        return best
