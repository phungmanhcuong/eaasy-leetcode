class Solution:
    def maxValidPairSum(self, nums: List[int], k: int) -> int:
        best = left_max = -inf  # left_max: largest nums[i] with i <= j - k
        for j in range(k, len(nums)):
            left_max = max(left_max, nums[j - k])
            best = max(best, left_max + nums[j])
        return best
