class Solution:
    def findPrefixScore(self, nums: List[int]) -> List[int]:
        res, top, score = [], 0, 0
        for x in nums:
            top = max(top, x)  # the largest number so far
            score += x + top  # this number's conversion
            res.append(score)
        return res
