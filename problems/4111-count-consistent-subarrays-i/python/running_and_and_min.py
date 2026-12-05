class Solution:
    def countConsistent(self, nums: List[int]) -> int:
        count = 0
        for i in range(len(nums)):
            acc, low = nums[i], nums[i]
            for x in nums[i:]:
                acc &= x
                low = min(low, x)
                count += acc == low
        return count
