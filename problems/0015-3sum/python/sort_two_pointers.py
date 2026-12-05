class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        res = []
        n = len(nums)
        for i in range(n - 2):
            if nums[i] > 0:
                break  # the smallest of the three is positive: the sum cannot be 0
            if i > 0 and nums[i] == nums[i - 1]:
                continue  # this first value was already handled
            lo, hi = i + 1, n - 1
            while lo < hi:
                total = nums[i] + nums[lo] + nums[hi]
                if total < 0:
                    lo += 1
                elif total > 0:
                    hi -= 1
                else:
                    res.append([nums[i], nums[lo], nums[hi]])
                    lo += 1
                    hi -= 1
                    while lo < hi and nums[lo] == nums[lo - 1]:
                        lo += 1  # skip equal second values
                    while lo < hi and nums[hi] == nums[hi + 1]:
                        hi -= 1  # skip equal third values
        return res
