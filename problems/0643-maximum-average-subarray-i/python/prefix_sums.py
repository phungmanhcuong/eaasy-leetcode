class Solution:
    def findMaxAverage(self, nums: List[int], k: int) -> float:
        prefix = list(accumulate(nums, initial=0))
        # prefix[end] - prefix[end - k] is the sum of nums[end - k : end]
        return max(prefix[end] - prefix[end - k] for end in range(k, len(nums) + 1)) / k
