class Solution:
    def maxOperations(self, nums: List[int]) -> int:
        score = nums[0] + nums[1]  # the first operation sets the score
        ops = 0
        for i in range(0, len(nums) - 1, 2):
            if nums[i] + nums[i + 1] != score:
                break
            ops += 1
        return ops
