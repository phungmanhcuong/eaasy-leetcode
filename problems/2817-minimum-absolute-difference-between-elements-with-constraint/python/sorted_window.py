class Solution:
    def minAbsoluteDifference(self, nums: List[int], x: int) -> int:
        far = []  # sorted values at least x indexes to the left
        best = inf
        for j in range(x, len(nums)):
            insort(far, nums[j - x])  # this index just became far enough from j
            v = nums[j]
            k = bisect_left(far, v)
            if k < len(far):
                best = min(best, far[k] - v)  # closest value above
            if k > 0:
                best = min(best, v - far[k - 1])  # closest value below
        return best
