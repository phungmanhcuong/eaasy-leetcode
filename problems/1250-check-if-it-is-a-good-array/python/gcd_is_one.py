class Solution:
    def isGoodArray(self, nums: List[int]) -> bool:
        g = 0
        for x in nums:
            g = gcd(g, x)
            if g == 1:
                return True  # it cannot get any smaller
        return False
