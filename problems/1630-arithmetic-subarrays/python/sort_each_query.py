class Solution:
    def checkArithmeticSubarrays(self, nums: List[int], l: List[int], r: List[int]) -> List[bool]:
        res = []
        for lo, hi in zip(l, r):
            piece = sorted(nums[lo : hi + 1])
            res.append(all(piece[i] - piece[i - 1] == piece[1] - piece[0] for i in range(2, len(piece))))
        return res
