class Solution:
    def minMirrorPairDistance(self, nums: List[int]) -> int:
        latest = {}  # reverse(nums[i]) -> latest i
        best = inf
        for j, x in enumerate(nums):
            if x in latest:
                best = min(best, j - latest[x])  # an earlier number whose reverse is x
            latest[int(str(x)[::-1])] = j  # leading zeros of the reverse disappear
        return -1 if best == inf else best
