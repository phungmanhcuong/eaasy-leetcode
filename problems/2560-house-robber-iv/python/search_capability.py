class Solution:
    def minCapability(self, nums: List[int], k: int) -> int:
        def robbed_with(cap: int) -> int:
            count, i = 0, 0
            while i < len(nums):
                if nums[i] <= cap:
                    count += 1
                    i += 2  # skip the next house: no two neighbours
                else:
                    i += 1
            return count

        lo, hi = min(nums), max(nums)
        while lo < hi:  # the smallest capability that still allows k robberies
            mid = (lo + hi) // 2
            if robbed_with(mid) >= k:
                hi = mid
            else:
                lo = mid + 1
        return lo
