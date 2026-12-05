class Solution:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        res = []
        for x in nums:
            if x % 2 == 0:
                res.append(-1)
                continue
            t = 0
            while x >> t & 1:
                t += 1
            res.append(x - (1 << (t - 1)))
        return res
