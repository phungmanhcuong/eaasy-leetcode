class Solution:
    def countDominantElements(self, nums: List[int]) -> int:
        n, count = len(nums), 0
        for i, x in enumerate(nums):
            near = nums[max(0, i - 1):i] + nums[i + 1:i + 2]  # the neighbours it has
            if not near or x * len(near) >= sum(near):  # at least the average, without fractions
                count += 1
        return count
