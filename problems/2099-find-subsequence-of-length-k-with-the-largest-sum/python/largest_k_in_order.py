class Solution:
    def maxSubsequence(self, nums: List[int], k: int) -> List[int]:
        keep = sorted(sorted(range(len(nums)), key=lambda i: -nums[i])[:k])  # k largest, then original order
        return [nums[i] for i in keep]
