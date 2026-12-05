class Solution:
    def increasingTriplet(self, nums: List[int]) -> bool:
        n = len(nums)
        max_after = [-inf] * n  # max_after[i]: largest value at an index > i
        for i in range(n - 2, -1, -1):
            max_after[i] = max(max_after[i + 1], nums[i + 1])
        min_before = inf  # smallest value at an index < j
        for j, x in enumerate(nums):
            if min_before < x < max_after[j]:
                return True  # x can be the middle of a triplet
            min_before = min(min_before, x)
        return False
