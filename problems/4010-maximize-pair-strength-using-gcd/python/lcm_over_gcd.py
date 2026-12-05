class Solution:
    def maxPairStrength(self, nums: List[int]) -> int:
        best = 0
        for i in range(len(nums)):
            a = nums[i]
            for b in nums[i + 1:]:
                g = gcd(a, b)
                best = max(best, (a // g) * (b // g))  # a * b / g^2
        return best
