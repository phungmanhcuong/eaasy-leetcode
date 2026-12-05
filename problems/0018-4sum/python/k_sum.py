class Solution:
    def fourSum(self, nums: List[int], target: int) -> List[List[int]]:
        nums.sort()
        n = len(nums)

        def k_sum(start: int, k: int, target: int) -> List[List[int]]:
            """All distinct groups of k values from the sorted nums[start:] that add up to target."""
            if n - start < k:
                return []
            # the smallest possible sum is k times the first value, the largest k times the last: prune
            if nums[start] * k > target or nums[-1] * k < target:
                return []
            res = []
            if k == 2:
                lo, hi = start, n - 1
                while lo < hi:
                    total = nums[lo] + nums[hi]
                    if total < target:
                        lo += 1
                    elif total > target:
                        hi -= 1
                    else:
                        res.append([nums[lo], nums[hi]])
                        lo += 1
                        hi -= 1
                        while lo < hi and nums[lo] == nums[lo - 1]:
                            lo += 1
                return res
            for i in range(start, n - k + 1):
                if i > start and nums[i] == nums[i - 1]:
                    continue
                for tail in k_sum(i + 1, k - 1, target - nums[i]):
                    res.append([nums[i]] + tail)
            return res

        return k_sum(0, 4, target)
