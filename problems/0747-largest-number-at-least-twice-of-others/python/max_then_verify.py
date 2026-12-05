class Solution:
    def dominantIndex(self, nums: List[int]) -> int:
        best = max(range(len(nums)), key=nums.__getitem__)
        if all(nums[best] >= 2 * x for i, x in enumerate(nums) if i != best):
            return best
        return -1
