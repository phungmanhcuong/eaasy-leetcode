class Solution:
    def subarrayGCD(self, nums: List[int], k: int) -> int:
        count = 0
        for i in range(len(nums)):
            g = 0
            for x in nums[i:]:
                g = gcd(g, x)
                if g % k:
                    break  # the gcd only shrinks: it can never be k again
                count += g == k
        return count
