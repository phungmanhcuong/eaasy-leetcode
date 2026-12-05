class Solution:
    def subarrayLCM(self, nums: List[int], k: int) -> int:
        count = 0
        for i in range(len(nums)):
            l = 1
            for x in nums[i:]:
                l = l // gcd(l, x) * x
                if k % l:
                    break  # the LCM only grows: it can never come back to k
                count += l == k
        return count
