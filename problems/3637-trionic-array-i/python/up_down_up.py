class Solution:
    def isTrionic(self, nums: List[int]) -> bool:
        n, i = len(nums), 0
        while i + 1 < n and nums[i] < nums[i + 1]:
            i += 1  # first part: going up
        p = i
        while i + 1 < n and nums[i] > nums[i + 1]:
            i += 1  # second part: going down
        q = i
        while i + 1 < n and nums[i] < nums[i + 1]:
            i += 1  # third part: going up
        return 0 < p < q < i == n - 1
