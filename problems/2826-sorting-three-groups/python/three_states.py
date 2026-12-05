class Solution:
    def minimumOperations(self, nums: List[int]) -> int:
        best = [0] * 4  # best[v]: longest non-decreasing subsequence ending with value v
        for x in nums:
            best[x] = max(best[1:x + 1]) + 1  # extend anything ending with a value up to x
        return len(nums) - max(best)  # remove everything else
