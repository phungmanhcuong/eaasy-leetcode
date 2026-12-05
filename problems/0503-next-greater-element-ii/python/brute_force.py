class Solution:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = []
        for i, x in enumerate(nums):
            res.append(next((nums[(i + s) % n] for s in range(1, n) if nums[(i + s) % n] > x), -1))
        return res
