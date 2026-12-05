class Solution:
    def canBeIncreasing(self, nums: List[int]) -> bool:
        def increasing_without(skip: int) -> bool:
            rest = nums[:skip] + nums[skip + 1 :]
            return all(a < b for a, b in zip(rest, rest[1:]))

        for i in range(1, len(nums)):
            if nums[i] <= nums[i - 1]:  # the first problem: one of these two must go
                return increasing_without(i - 1) or increasing_without(i)
        return True  # already strictly increasing: removing any number keeps it so
