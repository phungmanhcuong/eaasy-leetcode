class Solution:
    def minimumOperations(self, nums: List[int]) -> int:
        seen = set()
        for i in range(len(nums) - 1, -1, -1):
            if nums[i] in seen:  # nums[i] appears again later
                return i // 3 + 1  # remove everything up to index i
            seen.add(nums[i])
        return 0  # already all different
