class Solution:
    def largestInteger(self, nums: List[int], k: int) -> int:
        count = Counter(nums)
        if k == len(nums):
            return max(nums)  # one window holds everything
        if k == 1:
            return max((x for x in nums if count[x] == 1), default=-1)  # each window is one number
        ends = [x for x in (nums[0], nums[-1]) if count[x] == 1]  # only the ends sit in a single window
        return max(ends, default=-1)
