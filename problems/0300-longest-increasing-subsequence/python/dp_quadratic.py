class Solution:
    def lengthOfLIS(self, nums: List[int]) -> int:
        n = len(nums)
        best = [1] * n  # best[i]: length of the longest increasing subsequence that ends at index i
        for i in range(n):
            for j in range(i):
                if nums[j] < nums[i] and best[j] + 1 > best[i]:
                    best[i] = best[j] + 1  # extend a subsequence that ends at j
        return max(best)
