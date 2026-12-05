class Solution:
    def findMissingElements(self, nums: List[int]) -> List[int]:
        present = set(nums)
        return [v for v in range(min(nums) + 1, max(nums)) if v not in present]
