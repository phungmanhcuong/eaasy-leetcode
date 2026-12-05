class Solution:
    def checkPossibility(self, nums: List[int]) -> bool:
        def is_sorted(a: List[int]) -> bool:
            return all(x <= y for x, y in zip(a, a[1:]))

        for i in range(len(nums) - 1):
            if nums[i] > nums[i + 1]:
                # one of the two elements of the first descent has to change
                lowered = nums[:i] + [nums[i + 1]] + nums[i + 1:]
                raised = nums[:i + 1] + [nums[i]] + nums[i + 2:]
                return is_sorted(lowered) or is_sorted(raised)
        return True
