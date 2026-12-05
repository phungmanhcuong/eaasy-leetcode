class Solution:
    def distinctDifferenceArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        suffix = [0] * (n + 1)  # suffix[i]: distinct values in nums[i:]
        seen = set()
        for i in range(n - 1, -1, -1):
            seen.add(nums[i])
            suffix[i] = len(seen)
        seen.clear()
        res = []
        for i, x in enumerate(nums):
            seen.add(x)
            res.append(len(seen) - suffix[i + 1])  # prefix up to i minus the suffix after i
        return res
