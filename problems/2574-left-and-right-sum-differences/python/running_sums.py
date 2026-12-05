class Solution:
    def leftRightDifference(self, nums: List[int]) -> List[int]:
        total, left, res = sum(nums), 0, []
        for x in nums:
            res.append(abs(left - (total - left - x)))  # left sum vs right sum
            left += x
        return res
