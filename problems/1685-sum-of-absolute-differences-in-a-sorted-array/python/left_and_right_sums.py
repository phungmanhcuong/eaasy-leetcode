class Solution:
    def getSumAbsoluteDifferences(self, nums: List[int]) -> List[int]:
        n, total = len(nums), sum(nums)
        res = []
        left = 0  # sum of the numbers before i (all smaller or equal: the array is sorted)
        for i, x in enumerate(nums):
            right = total - left - x  # sum of the numbers after i (all larger or equal)
            res.append((i * x - left) + (right - (n - 1 - i) * x))
            left += x
        return res
