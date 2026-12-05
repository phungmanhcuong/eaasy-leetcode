class Solution:
    def maxWidthRamp(self, nums: List[int]) -> int:
        best = 0
        smallest_index = len(nums)  # smallest index among the values not larger than the current one
        for j in sorted(range(len(nums)), key=nums.__getitem__):  # stable: equal values in index order
            best = max(best, j - smallest_index)
            smallest_index = min(smallest_index, j)
        return best
