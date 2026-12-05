class Solution:
    def sortedSquares(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [0] * n
        lo, hi = 0, n - 1
        for write in range(n - 1, -1, -1):
            # the largest absolute value among the remaining elements is at one of the two ends
            if abs(nums[lo]) > abs(nums[hi]):
                res[write] = nums[lo] * nums[lo]
                lo += 1
            else:
                res[write] = nums[hi] * nums[hi]
                hi -= 1
        return res
