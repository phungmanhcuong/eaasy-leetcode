class Solution:
    def fourSum(self, nums: List[int], target: int) -> List[List[int]]:
        nums.sort()
        res = []
        n = len(nums)
        for a in range(n - 3):
            if a > 0 and nums[a] == nums[a - 1]:
                continue  # same first value as before
            for b in range(a + 1, n - 2):
                if b > a + 1 and nums[b] == nums[b - 1]:
                    continue  # same second value as before
                rest = target - nums[a] - nums[b]
                lo, hi = b + 1, n - 1
                while lo < hi:
                    total = nums[lo] + nums[hi]
                    if total < rest:
                        lo += 1
                    elif total > rest:
                        hi -= 1
                    else:
                        res.append([nums[a], nums[b], nums[lo], nums[hi]])
                        lo += 1
                        hi -= 1
                        while lo < hi and nums[lo] == nums[lo - 1]:
                            lo += 1
                        while lo < hi and nums[hi] == nums[hi + 1]:
                            hi -= 1
        return res
