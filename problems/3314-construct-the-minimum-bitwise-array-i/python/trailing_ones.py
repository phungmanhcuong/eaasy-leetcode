class Solution:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        res = []
        for x in nums:
            if x % 2 == 0:
                res.append(-1)  # a | (a + 1) is always odd
                continue
            t = 0  # length of the block of trailing 1s
            while x >> t & 1:
                t += 1
            res.append(x - (1 << (t - 1)))  # clear the top bit of that block
        return res
