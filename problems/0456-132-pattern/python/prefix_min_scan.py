class Solution:
    def find132pattern(self, nums: List[int]) -> bool:
        min_before = inf  # smallest value at an index < j: the best '1' for this j
        for j, mid in enumerate(nums):
            if min_before < mid:
                for k in range(j + 1, len(nums)):
                    if min_before < nums[k] < mid:
                        return True
            min_before = min(min_before, mid)
        return False
